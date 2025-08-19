package com.ss.android.ugc.aweme.emoji.interactive;

import X.C0HQ8;
import X.C1737230vCQ;
import X.C1737250vCS;
import X.C1737470vCo;
import X.C1737480vCp;
import X.C535760Kt1;
import X.C556801zX;
import X.InterfaceC1740140vH7;
import Y.ACallableS421S0100000_34;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.bean.AnimateIcon;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMResourceStaticTypeSettings;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveEmojiPanelNumSetting;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveResourceUpdateSetting;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveResourcesCopySetting;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.model.ResourceVariant;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMResourceOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InteractiveResourceLoader {
    public static boolean LJIILLIIL;
    public final CopyOnWriteArraySet<InteractiveEmojiResource> LIZ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InteractiveEmojiResource> LIZIZ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArrayList<InterfaceC1740140vH7> LIZJ = new CopyOnWriteArrayList<>();
    public final String LIZLLL;
    public List<InteractiveEmojiResource> LJ;
    public List<InteractiveEmojiResource> LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public Resources LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;
    public boolean LJIILJJIL;
    public final C556801zX LJIILL;

    static {
        StringBuilder sb = StringBuilderCache.get();
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        sb.append("Inter_Emoji_Res");
        sb.append("_emoji");
        StringBuilderCache.release(sb);
        LJIILLIIL = true;
    }

    public final Set<InteractiveEmojiResource> LJIIJJI() {
        if (!PlatformAbility.LIZIZ.getEmoji().LIZ()) {
            return this.LIZ;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.LIZ);
        hashSet.addAll(this.LIZIZ);
        return hashSet;
    }

    public final Keva LJIILIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIIJ);
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public final List<InteractiveEmojiResource> LJIILLIIL() {
        List<InteractiveEmojiResource> list = this.LJFF;
        if (list == null) {
            list = this.LJ;
        }
        if (list != null && list.isEmpty()) {
            this.LJIILL.LIZ("getValidResources", false);
            List<InteractiveEmojiResource> list2 = this.LJFF;
            if (list2 == null) {
                return this.LJ;
            }
            return list2;
        }
        return list;
    }

    public final List<InteractiveEmojiResource> LJIIZILJ() {
        Set mutableSet;
        if (!PlatformAbility.LIZIZ.getEmoji().LIZ()) {
            return LJIILLIIL();
        }
        List<InteractiveEmojiResource> listLJIILLIIL = LJIILLIIL();
        if (listLJIILLIIL != null && (mutableSet = CollectionsKt___CollectionsKt.toMutableSet(listLJIILLIIL)) != null) {
            mutableSet.addAll(this.LIZIZ);
            return CollectionsKt___CollectionsKt.toMutableList((Collection) mutableSet);
        }
        return null;
    }

    public InteractiveResourceLoader() {
        String absolutePath = C535760Kt1.LIZ("interactive_emoji").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        this.LIZLLL = absolutePath;
        this.LJIIJ = "im_copy_emoji_resource";
        this.LJIIJJI = "im_copy_emoji_resource_key";
        this.LJIIL = "im_emoji_resource_last_clear_key";
        this.LJIILIIL = 86400000;
        this.LJIILL = new C556801zX("InteractiveResourceLoader", AFLambdaS332S0000000_34.get$arr$(69));
    }

    public final List<InteractiveEmojiResource> LJIILL() {
        long jLongValue;
        long jLongValue2;
        ArrayList arrayList = new ArrayList();
        Iterator<InteractiveEmojiResource> it = this.LIZ.iterator();
        while (it.hasNext()) {
            InteractiveEmojiResource next = it.next();
            Long lLJIJJ = next.LJIJJ();
            if (lLJIJJ != null) {
                jLongValue = lLJIJJ.longValue();
            } else {
                jLongValue = 0;
            }
            Long lLJIJI = next.LJIJI();
            if (lLJIJI != null) {
                jLongValue2 = lLJIJI.longValue();
            } else {
                jLongValue2 = Long.MAX_VALUE;
            }
            long serverTime = PlatformAbility.LIZIZ.getNetwork().getServerTime();
            if (jLongValue <= serverTime && serverTime <= jLongValue2) {
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void LIZ() {
        List<InteractiveEmojiResource> list;
        InteractiveEmojiResource interactiveEmojiResource;
        String string;
        Object next;
        Keva kevaLJIILIIL = LJIILIIL();
        long j = 0;
        if (kevaLJIILIIL != null) {
            j = kevaLJIILIIL.getLong(this.LJIIL, 0L);
        }
        if (InteractiveResourcesCopySetting.LIZ(4) && (list = this.LJFF) != null && (!list.isEmpty()) && System.currentTimeMillis() - j > this.LJIILIIL) {
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = new File(this.LIZLLL).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    List<InteractiveEmojiResource> list2 = this.LJFF;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((InteractiveEmojiResource) next).LJI(), file.getName())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        interactiveEmojiResource = (InteractiveEmojiResource) next;
                    } else {
                        interactiveEmojiResource = null;
                    }
                    if (interactiveEmojiResource == null) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        arrayList.add(absolutePath);
                    } else {
                        File[] fileArrListFiles2 = file.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file2 : fileArrListFiles2) {
                                Long lLJIJ = interactiveEmojiResource.LJIJ();
                                if (lLJIJ != null) {
                                    string = lLJIJ.toString();
                                } else {
                                    string = null;
                                }
                                if (!Intrinsics.areEqual(string, file2.getName())) {
                                    String absolutePath2 = file2.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                    arrayList.add(absolutePath2);
                                }
                            }
                        }
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearResourceTask clearEmoji,clearDirs ");
            sb.append(arrayList.size());
            IMLog.i(StringBuilderCache.release(sb));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (C0HQ8.LJIILL(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("clearResourceTask clearEmoji ,path ");
                    sb2.append(str);
                    IMLog.i(StringBuilderCache.release(sb2));
                    C0HQ8.LJIIIIZZ(str);
                }
            }
            Keva kevaLJIILIIL2 = LJIILIIL();
            if (kevaLJIILIIL2 != null) {
                kevaLJIILIIL2.storeLong(this.LJIIL, System.currentTimeMillis());
            }
        }
        if (InteractiveResourcesCopySetting.LIZ(16)) {
            String strLIZJ = C1737230vCQ.LIZJ("INTERACTIVE");
            if (C0HQ8.LJIILL(strLIZJ)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("clearResourceTask clearLOldEmoji, path ");
                sb3.append(strLIZJ);
                IMLog.i(StringBuilderCache.release(sb3));
                C0HQ8.LJIIIIZZ(strLIZJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0070 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader.LIZJ():void");
    }

    public final String LJII(InteractiveEmojiResource interactiveEmojiResource) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ(interactiveEmojiResource));
        sb.append('/');
        sb.append(LJI(interactiveEmojiResource));
        return StringBuilderCache.release(sb);
    }

    public final String LJIIJ(InteractiveEmojiResource interactiveEmojiResource) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ(interactiveEmojiResource));
        sb.append('/');
        sb.append(LJIIIZ(interactiveEmojiResource));
        return StringBuilderCache.release(sb);
    }

    public static boolean LJ(InteractiveEmojiResource interactiveEmojiResource) {
        if (ABIMResourceOpt.LIZ() && ArraysKt___ArraysKt.contains((String[]) IMResourceStaticTypeSettings.LIZIZ.getValue(), interactiveEmojiResource.LJ()) && Intrinsics.areEqual(interactiveEmojiResource.LJ(), interactiveEmojiResource.LJIILJJIL())) {
            return true;
        }
        return false;
    }

    public static String LJI(InteractiveEmojiResource interactiveEmojiResource) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anim_");
        sb.append(interactiveEmojiResource.LJ());
        sb.append('_');
        sb.append(interactiveEmojiResource.LJIJ());
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIZ(InteractiveEmojiResource interactiveEmojiResource) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("static_");
        sb.append(interactiveEmojiResource.LJIILJJIL());
        sb.append('_');
        sb.append(interactiveEmojiResource.LJIJ());
        return StringBuilderCache.release(sb);
    }

    public final String LJIIIIZZ(InteractiveEmojiResource interactiveEmojiResource) {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZLLL);
        sb2.append('/');
        sb2.append(interactiveEmojiResource.LJI());
        sb.append(StringBuilderCache.release(sb2));
        sb.append('/');
        sb.append(interactiveEmojiResource.LJIJ());
        return StringBuilderCache.release(sb);
    }

    public final Pair<List<InteractiveEmojiResource>, List<InteractiveEmojiResource>> LJIILJJIL(List<InteractiveEmojiResource> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (InteractiveEmojiResource interactiveEmojiResource : list) {
            if (LJIJ(interactiveEmojiResource)) {
                arrayList.add(interactiveEmojiResource);
            } else {
                arrayList2.add(interactiveEmojiResource);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public final void LJFF(List<InteractiveEmojiResource> list) {
        if (!PlatformAbility.LIZIZ.getEmoji().LIZ()) {
            return;
        }
        this.LIZIZ.clear();
        for (InteractiveEmojiResource interactiveEmojiResource : list) {
            List<ResourceVariant> listLJIILIIL = interactiveEmojiResource.LJIILIIL();
            if (listLJIILIIL != null) {
                Iterator<T> it = listLJIILIIL.iterator();
                while (it.hasNext()) {
                    InteractiveEmojiResource interactiveEmojiResourceLIZ = interactiveEmojiResource.LIZ(((ResourceVariant) it.next()).getDisplayName());
                    if (interactiveEmojiResourceLIZ != null && interactiveEmojiResourceLIZ.f9694t) {
                        if (this.LIZIZ.contains(interactiveEmojiResourceLIZ)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("loadResourceToCacheAndNotify, subEmojiResource already exist ");
                            sb.append(interactiveEmojiResourceLIZ.LJI());
                            sb.append(", parent name ");
                            sb.append(interactiveEmojiResource.LJI());
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                        this.LIZIZ.add(interactiveEmojiResourceLIZ);
                    }
                }
            }
        }
    }

    public final boolean LJIJ(InteractiveEmojiResource interactiveEmojiResource) {
        boolean z;
        if (IMInternalProxy.get().getExperimentService().LJLLLLLL()) {
            return true;
        }
        String strLJII = LJII(interactiveEmojiResource);
        String strLJIIJ = LJIIJ(interactiveEmojiResource);
        boolean zLJIILL = C0HQ8.LJIILL(strLJII);
        boolean zLJIILL2 = C0HQ8.LJIILL(strLJIIJ);
        if (LJ(interactiveEmojiResource)) {
            z = zLJIILL2;
            if (!z) {
            }
            return z;
        }
        if (zLJIILL && zLJIILL2) {
            return true;
        }
        z = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isResourceReady ");
        sb.append(interactiveEmojiResource.LJI());
        sb.append(' ');
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        return z;
    }

    public final void LIZLLL(InteractiveEmojiResource interactiveEmojiResource) {
        if (IMInternalProxy.get().getExperimentService().LJLLLLLL()) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        if (!C0HQ8.LJIILL(LJIIJ(interactiveEmojiResource))) {
            C1737480vCp c1737480vCp = new C1737480vCp();
            c1737480vCp.LIZIZ = interactiveEmojiResource.LJIILL();
            c1737480vCp.LIZJ = LJIIIIZZ(interactiveEmojiResource);
            c1737480vCp.LIZLLL = LJIIIZ(interactiveEmojiResource);
            c1737480vCp.LJFF = false;
            c1737480vCp.LJI = "";
            c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.0vCW
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo entity) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadStaticEmoji onSuccessed ");
                    sb.append(entity);
                    IMLog.i(StringBuilderCache.release(sb));
                    InteractiveResourceLoader interactiveResourceLoader = this.a;
                    interactiveResourceLoader.LJIJJ(interactiveResourceLoader.LJIILLIIL());
                }
            };
            boolean zLIZ = C1737470vCo.LIZ(c1737480vCp, "interactive_emoji_res_static");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadStaticEmoji ");
            sb.append(interactiveEmojiResource.LJI());
            sb.append(" ,startDownload ");
            sb.append(zLIZ);
            IMLog.i(StringBuilderCache.release(sb));
        }
        if (!LJ(interactiveEmojiResource) && !C0HQ8.LJIILL(LJII(interactiveEmojiResource))) {
            C1737480vCp c1737480vCp2 = new C1737480vCp();
            c1737480vCp2.LIZIZ = interactiveEmojiResource.LJFF();
            c1737480vCp2.LIZJ = LJIIIIZZ(interactiveEmojiResource);
            c1737480vCp2.LIZLLL = LJI(interactiveEmojiResource);
            c1737480vCp2.LJFF = false;
            c1737480vCp2.LJII = new AbsDownloadListener() { // from class: X.0vCV
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo entity) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("downloadAnimEmoji onSuccessed ");
                    sb2.append(entity);
                    IMLog.i(StringBuilderCache.release(sb2));
                    InteractiveResourceLoader interactiveResourceLoader = this.a;
                    interactiveResourceLoader.LJIJJ(interactiveResourceLoader.LJIILLIIL());
                }
            };
            boolean zLIZ2 = C1737470vCo.LIZ(c1737480vCp2, "interactive_emoji_res_anim");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("downloadAnimEmoji ");
            sb2.append(interactiveEmojiResource.LJI());
            sb2.append("，startDownload ");
            sb2.append(zLIZ2);
            IMLog.i(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(java.lang.String r5) {
        /*
            r4 = this;
            java.util.List<com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource> r0 = r4.LJFF
            r3 = 0
            if (r0 == 0) goto L24
            java.util.Iterator r2 = r0.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource r0 = (com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource) r0
            java.lang.String r0 = r0.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L9
        L20:
            com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource r1 = (com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource) r1
            if (r1 != 0) goto L5c
        L24:
            java.util.List<com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource> r0 = r4.LJ
            r2 = 0
            if (r0 == 0) goto L37
            boolean r1 = r0.isEmpty()
            r0 = 1
            if (r1 != r0) goto L37
            X.01zX r1 = r4.LJIILL
            java.lang.String r0 = "tryReloadResource"
            r1.LIZ(r0, r2)
        L37:
            java.util.List<com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource> r0 = r4.LJ
            if (r0 == 0) goto L91
            java.util.Iterator r2 = r0.iterator()
        L3f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L57
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource r0 = (com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource) r0
            java.lang.String r0 = r0.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L3f
            r3 = r1
        L57:
            com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource r3 = (com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource) r3
            r1 = r3
            if (r1 == 0) goto L91
        L5c:
            boolean r0 = r4.LJIJ(r1)
            if (r0 != 0) goto L6d
            r4.LIZLLL(r1)
            java.lang.String r0 = "tryReloadResource downloadResources"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return
        L6b:
            r1 = r3
            goto L20
        L6d:
            java.lang.String r0 = "tryReloadResource isResourceReady,reload to cache"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            java.util.List r0 = r4.LJIILLIIL()
            r4.LJIJJ(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "no resource "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " find"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader.LJIJJLI(java.lang.String):void");
    }

    public final void LJIJJ(List<InteractiveEmojiResource> list) {
        Integer numValueOf;
        boolean z;
        int i;
        List<InteractiveEmojiResource> listLJIILLIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" loadResourceToCacheAndNotify start resources size = ");
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        boolean z2 = true;
        if ((!this.LJII || (i = this.LJI) == 0 || i != this.LIZ.size() || (listLJIILLIIL = LJIILLIIL()) == null || listLJIILLIIL.size() != this.LIZ.size()) && list != null) {
            Pair<List<InteractiveEmojiResource>, List<InteractiveEmojiResource>> pairLJIILJJIL = LJIILJJIL(list);
            List<InteractiveEmojiResource> first = pairLJIILJJIL.getFirst();
            if (first != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadResourceToCacheAndNotify,origin size ");
                sb2.append(this.LIZ.size());
                sb2.append(",now ");
                sb2.append(first.size());
                IMLog.i(StringBuilderCache.release(sb2));
                this.LIZ.clear();
                this.LIZ.addAll(first);
            }
            List<InteractiveEmojiResource> second = pairLJIILJJIL.getSecond();
            if (second != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loadResourceToCacheAndNotify, unExistResources size ");
                sb3.append(second.size());
                IMLog.i(StringBuilderCache.release(sb3));
            }
        }
        if (this.LIZ.size() > ((Number) InteractiveEmojiPanelNumSetting.LIZ.getValue()).intValue() || (list != null && this.LIZ.size() == list.size())) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILJJIL = z;
        if (!z && !InteractiveResourceUpdateSetting.LIZ()) {
            z2 = false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" loadResourceToCacheAndNotify end, all size: ");
        if (list != null) {
            numValueOf2 = Integer.valueOf(list.size());
        }
        sb4.append(numValueOf2);
        sb4.append(", downloadSize: ");
        sb4.append(this.LIZ.size());
        sb4.append(", canNotify ");
        sb4.append(z2);
        IMLog.i(StringBuilderCache.release(sb4));
        if (z2) {
            Task.call(new ACallableS421S0100000_34(this, 12), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final String LJIIL(String str, String str2) {
        List<InteractiveEmojiResource> listLJIILLIIL;
        Object next;
        if (!TextUtils.isEmpty(str) && (listLJIILLIIL = LJIILLIIL()) != null) {
            Iterator<T> it = listLJIILLIIL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((InteractiveEmojiResource) next).LJI(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InteractiveEmojiResource interactiveEmojiResource = (InteractiveEmojiResource) next;
            if (interactiveEmojiResource != null) {
                if (Intrinsics.areEqual(interactiveEmojiResource.LJIILJJIL(), str2)) {
                    return LJIIJ(interactiveEmojiResource);
                }
                if (Intrinsics.areEqual(interactiveEmojiResource.LJ(), str2)) {
                    return LJII(interactiveEmojiResource);
                }
            }
        }
        return "";
    }

    public final void LJIJI(String str, AnimateIcon animateIcon) {
        long endTime;
        String url;
        if (!TextUtils.isEmpty(str) || animateIcon != null) {
            Resources resources = new Resources();
            resources.setIconUrl(str);
            resources.setType("INTERACTIVE");
            resources.setAnimateIcon(animateIcon);
            this.LJIIIZ = resources;
            ImFrescoUtils.INSTANCE.getClass();
            ImFrescoUtils.LJFF(str, "InteractiveResourceLoader");
            if (DanmuEmojiSetting.LIZ().getEnablePreloadData() == 1) {
                long jLJIILL = IMInternalProxy.get().getUtilService().LJIILL();
                if (animateIcon != null) {
                    endTime = animateIcon.getEndTime();
                } else {
                    endTime = 0;
                }
                if (jLJIILL < endTime + 86400) {
                    IMLog.i("Mango_Danmu, start download animateIcon");
                    if (animateIcon != null) {
                        url = animateIcon.getUrl();
                    } else {
                        url = null;
                    }
                    ImFrescoUtils.LJFF(url, "animateIconLoader");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.emoji.model.Emoji LIZIZ(com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource r5, boolean r6) {
        /*
            com.ss.android.ugc.aweme.emoji.model.Emoji r3 = new com.ss.android.ugc.aweme.emoji.model.Emoji
            r3.<init>()
            java.lang.Long r0 = r5.LJIIIZ()
            if (r0 == 0) goto Ld6
            long r0 = r0.longValue()
        Lf:
            r3.setId(r0)
            java.lang.String r0 = r5.LJI()
            r3.setDisplayName(r0)
            java.lang.String r0 = r5.LJ()
            r3.setAnimateType(r0)
            java.lang.Boolean r0 = r5.LJIIIIZZ()
            if (r0 != 0) goto L28
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L28:
            r3.setHide(r0)
            java.lang.String r0 = r5.LJIILJJIL()
            r3.setStaticType(r0)
            int r0 = r5.getWidth()
            r3.setWidth(r0)
            int r0 = r5.getHeight()
            r3.setHeight(r0)
            java.lang.String r4 = r5.LJIILL()
            int r2 = r5.getWidth()
            int r1 = r5.getHeight()
            r0 = 0
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = X.C835690Wjc.LIZ(r2, r1, r0, r4)
            r3.setStaticUrl(r1)
            java.lang.String r4 = r5.LJFF()
            int r2 = r5.getWidth()
            int r1 = r5.getHeight()
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = X.C835690Wjc.LIZ(r2, r1, r0, r4)
            r3.setAnimateUrl(r1)
            int r1 = r5.LJIIL()
            r3.setResourceType(r1)
            r1 = 12
            r3.setStickerType(r1)
            java.util.List r1 = r5.LIZIZ()
            r3.setStaticUrlList(r1)
            java.lang.Long r1 = r5.LJIJ()
            if (r1 == 0) goto Ld4
            java.lang.String r1 = r1.toString()
        L84:
            r3.setVersion(r1)
            java.lang.String r2 = r5.LJIILLIIL()
            if (r2 == 0) goto Ld1
            int r1 = r2.length()
            if (r1 <= 0) goto Lcf
            r1 = 1
        L94:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Ld1
        L9e:
            r3.setStickerInfoSource(r2)
            java.util.Map r2 = r5.LJII()
            if (r2 == 0) goto Lcd
            java.lang.String r1 = "activity_scene"
            java.lang.Object r1 = r2.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        Laf:
            r3.setActivityScene(r1)
            java.util.Map r1 = r5.LJII()
            if (r1 == 0) goto Lc0
            java.lang.String r0 = "hint_content"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        Lc0:
            r3.setHintContent(r0)
            if (r6 == 0) goto Lcc
            java.util.List r0 = r5.LJIIZILJ()
            r3.setStickerQuickReplyList(r0)
        Lcc:
            return r3
        Lcd:
            r1 = r0
            goto Laf
        Lcf:
            r1 = 0
            goto L94
        Ld1:
            java.lang.String r2 = "system_provided"
            goto L9e
        Ld4:
            r1 = r0
            goto L84
        Ld6:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader.LIZIZ(com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource, boolean):com.ss.android.ugc.aweme.emoji.model.Emoji");
    }
}
