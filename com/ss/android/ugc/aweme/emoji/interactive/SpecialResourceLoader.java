package com.ss.android.ugc.aweme.emoji.interactive;

import X.C0HQ8;
import X.C1735960vAN;
import X.C1737230vCQ;
import X.C1737250vCS;
import X.C1737470vCo;
import X.C1737480vCp;
import X.C535760Kt1;
import X.C556801zX;
import X.InterfaceC1737520vCt;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveResourcesCopySetting;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.model.Relation;
import com.ss.android.ugc.aweme.emoji.resources.SpecialResManager;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class SpecialResourceLoader {
    public final String LIZ;
    public List<SpecialResources> LIZIZ;
    public List<SpecialResources> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public boolean LJII;
    public final int LJIIIIZZ;
    public final C556801zX LJIIIZ;

    public final Keva LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public SpecialResourceLoader() {
        StringBuilder sb = StringBuilderCache.get();
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        sb.append("Inter_Emoji_Res");
        sb.append("_special");
        StringBuilderCache.release(sb);
        String absolutePath = C535760Kt1.LIZ("special_resource").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        this.LIZ = absolutePath;
        this.LIZLLL = "im_copy_special_resource";
        this.LJ = "im_copy_special_resource_key";
        this.LJFF = "im_special_resource_last_clear_key";
        this.LJI = 86400000;
        this.LJIIIIZZ = DanmuEmojiSetting.LIZ().getSwitch();
        this.LJIIIZ = new C556801zX("SpecialResourceLoader", AFLambdaS332S0000000_34.get$arr$(70));
    }

    public final void LIZ() {
        Object next;
        List<SpecialResources> list;
        SpecialResources specialResources;
        Object next2;
        Keva kevaLJFF = LJFF();
        long j = 0;
        if (kevaLJFF != null) {
            j = kevaLJFF.getLong(this.LJFF, 0L);
        }
        if (InteractiveResourcesCopySetting.LIZ(8) && (list = this.LIZJ) != null && (!list.isEmpty()) && System.currentTimeMillis() - j > this.LJI) {
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = new File(this.LIZ).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    List<SpecialResources> list2 = this.LIZJ;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (Intrinsics.areEqual(((SpecialResources) next2).getName(), file.getName())) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        specialResources = (SpecialResources) next2;
                    } else {
                        specialResources = null;
                    }
                    if (specialResources == null) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        arrayList.add(absolutePath);
                    } else {
                        File[] fileArrListFiles2 = file.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file2 : fileArrListFiles2) {
                                if (!Intrinsics.areEqual(String.valueOf(specialResources.getVersion()), file2.getName())) {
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
            sb.append("clearSpecialResources clearSpecial,clearDirs ");
            sb.append(arrayList.size());
            IMLog.i(StringBuilderCache.release(sb));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (C0HQ8.LJIILL(str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("clearSpecialResources clearSpecial,path ");
                    sb2.append(str);
                    IMLog.i(StringBuilderCache.release(sb2));
                    C0HQ8.LJIIIIZZ(str);
                }
            }
            Keva kevaLJFF2 = LJFF();
            if (kevaLJFF2 != null) {
                kevaLJFF2.storeLong(this.LJFF, System.currentTimeMillis());
            }
        }
        if (InteractiveResourcesCopySetting.LIZ(32)) {
            String strLIZJ = C1737230vCQ.LIZJ("special_res");
            if (C0HQ8.LJIILL(strLIZJ)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("clearColdSpecialResources clearOldSpecial,path ");
                sb3.append(strLIZJ);
                IMLog.i(StringBuilderCache.release(sb3));
                C0HQ8.LJIIIIZZ(strLIZJ);
            }
        }
        File[] fileArrListFiles3 = new File(this.LIZ).listFiles();
        if (fileArrListFiles3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (File file3 : fileArrListFiles3) {
                List<SpecialResources> list3 = this.LIZJ;
                if (list3 != null) {
                    Iterator<T> it3 = list3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (Intrinsics.areEqual(((SpecialResources) next).getName(), file3.getName())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    SpecialResources specialResources2 = (SpecialResources) next;
                    if (specialResources2 != null && !Intrinsics.areEqual(specialResources2.getAdvance(), Boolean.TRUE) && Math.abs(System.currentTimeMillis() - file3.lastModified()) > 604800000) {
                        arrayList2.add(file3);
                    }
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                File file4 = (File) it4.next();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("clearColdSpecialResources ");
                sb4.append(file4.getName());
                sb4.append(" is expired, delete it");
                IMLog.i(StringBuilderCache.release(sb4));
                Intrinsics.checkNotNull(file4);
                FilesKt__UtilsKt.deleteRecursively(file4);
            }
        }
    }

    public final void LIZIZ() {
        String absolutePath;
        String[] list;
        long j = ((Keva) SpecialResManager.LIZ.getValue()).getLong("Special_Last_Save_Version_Key", 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1737230vCQ.LIZJ("special_res"));
        sb.append(j);
        File file = new File(StringBuilderCache.release(sb));
        int i = 0;
        if (file.exists() && (list = file.list()) != null && list.length != 0) {
            absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        } else {
            absolutePath = "";
        }
        if (!C0HQ8.LJIILL(absolutePath)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("copyColdSpecialResources, ");
            sb2.append(absolutePath);
            sb2.append(" !isFileExists");
            IMLog.i(StringBuilderCache.release(sb2));
            return;
        }
        Keva kevaLJFF = LJFF();
        if (kevaLJFF != null && kevaLJFF.getBoolean(this.LJ, false)) {
            IMLog.i("copyColdSpecialResources isCopySuc");
            return;
        }
        IMLog.i("copySpecialResourceTask start");
        if (this.LIZJ != null && (!r0.isEmpty()) && InteractiveResourcesCopySetting.LIZ(2)) {
            Keva kevaLJFF2 = LJFF();
            if (kevaLJFF2 != null) {
                kevaLJFF2.storeBoolean(this.LJ, true);
            }
            List<SpecialResources> list2 = this.LIZJ;
            if (list2 != null) {
                for (SpecialResources specialResources : list2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(absolutePath);
                    sb3.append('/');
                    sb3.append(specialResources.getName());
                    String strRelease = StringBuilderCache.release(sb3);
                    if (!C0HQ8.LJIILL(strRelease)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("copySpecialResourceTask,oldVideoPathByName ");
                        sb4.append(specialResources.getName());
                        sb4.append(" !exists()");
                        IMLog.i(StringBuilderCache.release(sb4));
                    } else {
                        String strLJ = LJ(specialResources);
                        if (C0HQ8.LJIILL(strLJ)) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("copySpecialResourceTask,specialFileSavePath ");
                            sb5.append(specialResources.getName());
                            sb5.append(" exists()");
                            IMLog.i(StringBuilderCache.release(sb5));
                        } else {
                            i++;
                            C0HQ8.LIZ(strRelease, strLJ);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("copySpecialResourceTask,copy suc ");
                            sb6.append(specialResources.getName());
                            IMLog.i(StringBuilderCache.release(sb6));
                        }
                    }
                }
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("copySpecialResourceTask copy finish,copyCount ");
            sb7.append(i);
            IMLog.i(StringBuilderCache.release(sb7));
            return;
        }
        IMLog.i("copySpecialResourceTask no need to copy");
    }

    public final String LJ(SpecialResources specialResources) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJII(specialResources));
        sb.append('/');
        sb.append(specialResources.getVersion());
        return StringBuilderCache.release(sb);
    }

    public final String LJII(SpecialResources specialResources) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('/');
        sb.append(specialResources.getName());
        return StringBuilderCache.release(sb);
    }

    public static ArrayList LIZLLL(File file) {
        if (file == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            if (file.isFile()) {
                arrayList.add(file);
            } else {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                    while (it.hasNext()) {
                        ArrayList arrayListLIZLLL = LIZLLL((File) it.next());
                        if (arrayListLIZLLL != null) {
                            arrayList.addAll(arrayListLIZLLL);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void LJIIIZ(SpecialResources specialResources) {
        try {
            String name = specialResources.getName();
            if (name != null && name.length() > 0) {
                File file = new File(this.LIZ, name);
                if (file.exists()) {
                    file.setLastModified(System.currentTimeMillis());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.int5.SpecialResourceLoader", "markResUsed", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LJIIIIZZ(SpecialResources specialResources) {
        File[] fileArrListFiles;
        String strLJ = LJ(specialResources);
        File file = new File(strLJ);
        if (C0HQ8.LJIILL(strLJ) && file.length() > 0 && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFileExist name ");
        sb.append(specialResources.getName());
        sb.append(" exist ");
        sb.append(file.exists());
        sb.append(' ');
        IMLog.i(StringBuilderCache.release(sb));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    public final List<Relation> LJI(List<C1735960vAN> specialEmojiIdConfigList) {
        boolean z;
        ArrayList mutableList;
        int iIntValue;
        InteractiveEmojiResource next;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(specialEmojiIdConfigList, "specialEmojiIdConfigList");
        List<SpecialResources> list = this.LIZJ;
        if (list == null) {
            list = this.LIZIZ;
        }
        boolean z2 = false;
        if (list != null && list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.LJIIIZ.LIZ("getSpecialEmojiRelationList", false);
            list = this.LIZJ;
            if ((list != null || (list = this.LIZIZ) != null) && list.isEmpty()) {
                IMLog.i("getSpecialEmojiRelationList resources?.isNullOrEmpty() == true");
                return null;
            }
        }
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(list);
        for (SpecialResources specialResources : list) {
            List<String> relationNameList = specialResources.getRelationNameList();
            if (relationNameList != null && relationNameList.isEmpty()) {
                IMLog.i("getSpecialEmojiRelationList relationNameList?.isNullOrEmpty() == true");
            } else {
                Intrinsics.checkNotNull(relationNameList);
                for (String str : relationNameList) {
                    if (TextUtils.isEmpty(str)) {
                        IMLog.i("getSpecialEmojiRelationList TextUtils.isEmpty(relationName)");
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        if (StringsKt__StringsKt.contains$default(str, Constants.ACCEPT_TIME_SEPARATOR_SP, z2, 2, (Object) null)) {
                            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default(StringsKt__StringsKt.trim((CharSequence) str).toString(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, z2, z2 ? 1 : 0, 6, (Object) null));
                        } else {
                            arrayList2.add(str);
                            mutableList = arrayList2;
                        }
                        if (mutableList.size() == specialEmojiIdConfigList.size()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (C1735960vAN c1735960vAN : specialEmojiIdConfigList) {
                                if (!TextUtils.isEmpty(c1735960vAN.LIZIZ)) {
                                    InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
                                    String str2 = c1735960vAN.LIZIZ;
                                    Iterator<InteractiveEmojiResource> it = C1737250vCS.LIZ.LJIIJJI().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(next.LJI(), str2)) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    InteractiveEmojiResource interactiveEmojiResource = next;
                                    if (interactiveEmojiResource != null && !Intrinsics.areEqual(interactiveEmojiResource.LJIIIIZZ(), Boolean.TRUE)) {
                                        Integer num = (Integer) linkedHashMap.get(c1735960vAN.LIZIZ);
                                        if (num != null) {
                                            iIntValue2 = num.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        String str3 = c1735960vAN.LIZIZ;
                                        Intrinsics.checkNotNull(str3);
                                        linkedHashMap.put(str3, Integer.valueOf(iIntValue2 + 1));
                                    }
                                }
                            }
                            for (Object obj : mutableList) {
                                Integer num2 = (Integer) linkedHashMap.get(obj);
                                if (num2 != null) {
                                    iIntValue = num2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                linkedHashMap.put(obj, Integer.valueOf(iIntValue - 1));
                            }
                            Iterator it2 = linkedHashMap.keySet().iterator();
                            boolean z3 = true;
                            while (it2.hasNext()) {
                                Integer num3 = (Integer) linkedHashMap.get(it2.next());
                                if (num3 == null || num3.intValue() != 0) {
                                    z3 = false;
                                }
                            }
                            if (z3) {
                                arrayList.add(specialResources);
                            }
                        }
                    }
                    z2 = false;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSpecialEmojiRelationList suc,size ");
        sb.append(arrayList.size());
        IMLog.i(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getSpecialEmojiRelationList result, \n ");
        sb2.append(arrayList);
        IMLog.i(StringBuilderCache.release(sb2));
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            SpecialResources specialResources2 = (SpecialResources) it3.next();
            Relation relation = new Relation();
            relation.setConfig(specialResources2.getConfig());
            relation.setType(specialResources2.getSpecialType());
            relation.setName(specialResources2.getName());
            arrayList3.add(relation);
        }
        return arrayList3;
    }

    public final void LIZJ(final SpecialResources specialResources, final Function1<? super Boolean, Unit> function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(specialResources.getName());
        sb.append('_');
        sb.append(specialResources.getVersion());
        sb.append(".zip");
        final String strRelease = StringBuilderCache.release(sb);
        String strLJ = LJ(specialResources);
        if (LJIIIIZZ(specialResources)) {
            function1.invoke(Boolean.TRUE);
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        C1737480vCp c1737480vCp = new C1737480vCp();
        c1737480vCp.LIZIZ = specialResources.getSpecialResourceUrl();
        c1737480vCp.LIZJ = LJII(specialResources);
        c1737480vCp.LIZLLL = strRelease;
        c1737480vCp.LJFF = true;
        c1737480vCp.LJI = strLJ;
        c1737480vCp.LJIIIIZZ = new InterfaceC1737520vCt() { // from class: X.0vCT
            @Override // X.InterfaceC1737520vCt
            public final void unZipFailed() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadSpecialResourcess unZipFailed, ");
                sb2.append(specialResources.getName());
                sb2.append(" version ");
                sb2.append(specialResources.getVersion());
                IMLog.i(StringBuilderCache.release(sb2));
                booleanRef.element = false;
                function1.invoke(Boolean.FALSE);
                IMInternalProxy.get().getMobService().LJI(specialResources.getName(), "", "specail zip", false);
                if (this.LJIIIIZZ == 1) {
                    IMInternalProxy.get().getMobService().LJIIIIZZ(0, specialResources.getName(), "unZipFailed");
                }
            }

            @Override // X.InterfaceC1737520vCt
            public final void unZipSucceed(String str) {
                booleanRef.element = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadSpecialResourcess unZipSucceed, ");
                sb2.append(specialResources.getName());
                sb2.append(" version ");
                sb2.append(specialResources.getVersion());
                IMLog.i(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LJII(specialResources));
                sb3.append('/');
                sb3.append(strRelease);
                C0HQ8.LJII(StringBuilderCache.release(sb3));
                if (booleanRef2.element && booleanRef.element) {
                    function1.invoke(Boolean.TRUE);
                    IMLog.i("downloadSpecialResourcess success");
                    IMInternalProxy.get().getMobService().LJI(specialResources.getName(), "", "specail zip", true);
                    if (this.LJIIIIZZ == 1) {
                        IMInternalProxy.get().getMobService().LJIIIIZZ(1, specialResources.getName(), null);
                        return;
                    }
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("downloadSpecialResourcess unZipSucceed, but downFailed , ");
                sb4.append(specialResources.getName());
                sb4.append(" version ");
                sb4.append(specialResources.getVersion());
                IMLog.i(StringBuilderCache.release(sb4));
            }
        };
        c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.0vCU
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                super.onCanceled(downloadInfo);
                function1.invoke(Boolean.FALSE);
                IMInternalProxy.get().getMobService().LJI(specialResources.getName(), "onCanceled", "specail download", false);
                if (this.LJIIIIZZ == 1) {
                    IMInternalProxy.get().getMobService().LJIIIIZZ(0, specialResources.getName(), "download canceled");
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                booleanRef2.element = true;
                if (booleanRef.element) {
                    function1.invoke(Boolean.TRUE);
                    IMLog.i("downloadSpecialResourcess success");
                    IMInternalProxy.get().getMobService().LJI(specialResources.getName(), "", "specail download", true);
                    if (this.LJIIIIZZ == 1) {
                        IMInternalProxy.get().getMobService().LJIIIIZZ(1, specialResources.getName(), null);
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadSpecialResourcess downSuccess, but unZip failed , ");
                sb2.append(specialResources.getName());
                sb2.append(" version ");
                sb2.append(specialResources.getVersion());
                IMLog.i(StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                function1.invoke(Boolean.FALSE);
                IMInternalProxy.get().getMobService().LJI(specialResources.getName(), "onFailed", "specail download", true);
                if (this.LJIIIIZZ == 1) {
                    InterfaceC1739030vFK mobService = IMInternalProxy.get().getMobService();
                    String name = specialResources.getName();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download failed: ");
                    sb2.append(baseException);
                    mobService.LJIIIIZZ(0, name, StringBuilderCache.release(sb2));
                }
            }
        };
        boolean zLIZ = C1737470vCo.LIZ(c1737480vCp, "interactive_emoji_res_special");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("downloadSpecialResources start ");
        sb2.append(specialResources.getName());
        sb2.append(",version ");
        sb2.append(specialResources.getVersion());
        sb2.append(", startDownload ");
        sb2.append(zLIZ);
        IMLog.i(StringBuilderCache.release(sb2));
    }
}
