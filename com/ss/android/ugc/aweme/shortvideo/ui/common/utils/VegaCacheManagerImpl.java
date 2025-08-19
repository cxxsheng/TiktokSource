package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0TF3;
import X.C0TQV;
import X.C0TXK;
import X.C505610JlU;
import X.C505670Jla;
import X.C505680Jlb;
import X.C505700Jld;
import X.InterfaceC505590JlS;
import android.util.LruCache;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.util.UriUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class VegaCacheManagerImpl implements IVegaCacheManager {
    public final C0TF3 LIZ = new C0TF3("VegaCacheManagerImpl");
    public final LruCache<Integer, C505610JlU> LIZIZ = new LruCache<>(8);
    public final LruCache<Integer, List<String>> LIZJ = new LruCache<>(8);
    public final Map<Integer, IVegaCacheManager.LazyNotifier> LIZLLL = Collections.synchronizedMap(new HashMap());
    public final Map<Integer, IVegaCacheManager.LazyVegaHashTagNotifier> LJ = Collections.synchronizedMap(new HashMap());
    public final Map<Integer, Boolean> LJFF = Collections.synchronizedMap(new HashMap());
    public final ArrayList<InterfaceC505590JlS> LJI = CollectionsKt__CollectionsKt.arrayListOf(new C505680Jlb(), new C505700Jld(), new C505670Jla());

    public static int LIZ(String str) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            if (jSONObjectOptJSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) != null) {
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.hashCode();
            }
            return str.hashCode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.ut.veg", "gcaid", "java/lang/Exception", ProfileManager.VERSION);
            return str.hashCode();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final boolean supportHandleClientKey(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        HashMap<String, List<String>> map = C0TXK.LIZ;
        HashMap<String, List<String>> map2 = C0TXK.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<String>> entry : map2.entrySet()) {
            if (entry.getValue().contains(str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.keySet());
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            return false;
        }
        ArrayList<InterfaceC505590JlS> arrayList = this.LJI;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator<InterfaceC505590JlS> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().LIZIZ(str2)) {
                return true;
            }
        }
        return false;
    }

    public static UrlModel LIZIZ(C505610JlU c505610JlU) {
        Integer numValueOf;
        String strLIZJ = c505610JlU.LIZJ();
        if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            UrlModel urlModel = new UrlModel();
            ArrayList arrayList = new ArrayList();
            arrayList.add(strLIZJ);
            urlModel.setUrlList(arrayList);
            return urlModel;
        }
        String strLIZLLL = c505610JlU.LIZLLL();
        if (strLIZLLL == null) {
            return null;
        }
        int iHashCode = strLIZLLL.hashCode();
        if (iHashCode != -1583150968) {
            if (iHashCode != 1382194030) {
                if (iHashCode != 1600382610 || !strLIZLLL.equals("awtevpmmurz2w6kh")) {
                    return null;
                }
                numValueOf = Integer.valueOf(R.drawable.__res_0x7f082780);
            } else {
                if (!strLIZLLL.equals("aw7c4z4ej0o3efzd")) {
                    return null;
                }
                numValueOf = Integer.valueOf(R.drawable.__res_0x7f082784);
            }
        } else {
            if (!strLIZLLL.equals("awbojmysanphc8b0")) {
                return null;
            }
            numValueOf = Integer.valueOf(R.drawable.__res_0x7f082793);
        }
        if (numValueOf == null) {
            return null;
        }
        UrlModel urlModel2 = new UrlModel();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(UriUtil.getUriForResourceId(numValueOf.intValue()).toString());
        urlModel2.setUrlList(arrayList2);
        return urlModel2;
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final Pair<String, String> getSourceInfoAnchorClientKeyInfo(String str, String str2) {
        boolean z;
        String strLIZLLL;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z || str2 == null) {
            return null;
        }
        C505610JlU c505610JlU = this.LIZIZ.get(Integer.valueOf(LIZ(str2)));
        if (c505610JlU == null || (strLIZLLL = c505610JlU.LIZLLL()) == null || StringsKt__StringsKt.isBlank(strLIZLLL)) {
            return null;
        }
        return new Pair<>("aw7c4z4ej0o3efzd", strLIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final Pair<Integer, List<String>> getVegaHashTagCacheInfo(String str, String sourceInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        int iLIZ = LIZ(sourceInfo);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return new Pair<>(Integer.valueOf(iLIZ), null);
        }
        List<String> list = this.LIZJ.get(Integer.valueOf(iLIZ));
        if (list == null) {
            return new Pair<>(Integer.valueOf(iLIZ), null);
        }
        return new Pair<>(Integer.valueOf(iLIZ), list);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final Pair<Integer, IVegaCacheManager.VegaAnchorInfo> getVegaAnchorCacheInfo(String str, String sourceInfo) {
        boolean z;
        String strLIZ;
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        int iLIZ = LIZ(sourceInfo);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return new Pair<>(Integer.valueOf(iLIZ), null);
        }
        C505610JlU c505610JlU = this.LIZIZ.get(Integer.valueOf(iLIZ));
        C0TF3 c0tf3 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVegaAnchorCacheInfo ：cacheId: ");
        sb.append(iLIZ);
        sb.append(", cache: ");
        sb.append(c505610JlU);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        if (c505610JlU != null && (strLIZ = c505610JlU.LIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            Integer numValueOf = Integer.valueOf(iLIZ);
            String strLIZ2 = c505610JlU.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            return new Pair<>(numValueOf, new IVegaCacheManager.VegaAnchorInfo(strLIZ2, LIZIZ(c505610JlU), c505610JlU.LIZLLL()));
        }
        return new Pair<>(Integer.valueOf(iLIZ), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00aa A[Catch: all -> 0x00cb, TryCatch #1 {all -> 0x00cb, blocks: (B:28:0x005e, B:33:0x0069, B:35:0x006f, B:37:0x0081, B:39:0x0087, B:41:0x0091, B:47:0x009e, B:53:0x00aa, B:54:0x00bc), top: B:66:0x005e }] */
    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String changeSourceInfo(java.lang.String r14, java.lang.String r15, com.ss.ugc.aweme.commerce.CommerceModel r16) {
        /*
            r13 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "changeSourceInfo"
            java.lang.String r4 = "c.s.a.u.aw.sho.ui.com.ut.veg"
            if (r15 != 0) goto Lb
            return r15
        Lb:
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L14
            r10.<init>(r15)     // Catch: java.lang.Throwable -> L14
            kotlin.Result.m1866constructorimpl(r10)     // Catch: java.lang.Throwable -> L14
            goto L1f
        L14:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r10)
        L1f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r10)
            r3 = 0
            if (r0 == 0) goto L27
            r10 = r3
        L27:
            org.json.JSONObject r10 = (org.json.JSONObject) r10
            if (r10 != 0) goto L2c
            return r15
        L2c:
            java.lang.String r9 = "data"
            org.json.JSONObject r8 = r10.optJSONObject(r9)
            if (r8 != 0) goto L35
            return r15
        L35:
            java.lang.String r0 = "product"
            java.lang.String r1 = r8.optString(r0)
            java.util.ArrayList<X.0JlS> r0 = r13.LJI
            java.util.Iterator r11 = r0.iterator()
        L41:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L59
            java.lang.Object r2 = r11.next()
            r0 = r2
            X.0JlS r0 = (X.InterfaceC505590JlS) r0
            boolean r0 = r0.LIZIZ(r1)
            if (r0 == 0) goto L41
        L54:
            X.0JlS r2 = (X.InterfaceC505590JlS) r2
            if (r2 != 0) goto L5b
            return r15
        L59:
            r2 = r3
            goto L54
        L5b:
            r12 = 0
            if (r14 == 0) goto L66
            boolean r0 = kotlin.text.StringsKt.isBlank(r14)     // Catch: java.lang.Throwable -> Lcb
            if (r0 != 0) goto L66
            r0 = 0
            goto L67
        L66:
            r0 = 1
        L67:
            if (r0 == 0) goto La7
            boolean r0 = com.ss.android.ugc.aweme.property.VegaAnchorConfig.LIZIZ()     // Catch: java.lang.Throwable -> Lcb
            if (r0 == 0) goto La7
            android.util.LruCache<java.lang.Integer, X.0JlU> r1 = r13.LIZIZ     // Catch: java.lang.Throwable -> Lcb
            int r0 = LIZ(r15)     // Catch: java.lang.Throwable -> Lcb
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lcb
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Lcb
            X.0JlU r0 = (X.C505610JlU) r0     // Catch: java.lang.Throwable -> Lcb
            if (r0 == 0) goto La7
            X.0JlR r11 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lcb
            if (r11 == 0) goto La7
            java.lang.String r0 = r11.LIZIZ()     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r1 = r11.LIZ()     // Catch: java.lang.Throwable -> Lcb
            if (r0 == 0) goto L99
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> Lcb
            if (r0 != 0) goto L99
            r0 = 0
            goto L9a
        L99:
            r0 = 1
        L9a:
            if (r0 != 0) goto La7
            if (r1 == 0) goto La4
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> Lcb
            if (r0 == 0) goto La5
        La4:
            r12 = 1
        La5:
            if (r12 == 0) goto La8
        La7:
            r11 = r3
        La8:
            if (r11 == 0) goto Lbc
            java.lang.String r1 = "effect_type"
            java.lang.String r0 = r11.LIZIZ()     // Catch: java.lang.Throwable -> Lcb
            r8.put(r1, r0)     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r1 = "effect_id"
            java.lang.String r0 = r11.LIZ()     // Catch: java.lang.Throwable -> Lcb
            r8.put(r1, r0)     // Catch: java.lang.Throwable -> Lcb
        Lbc:
            r2.LJ(r8)     // Catch: java.lang.Throwable -> Lcb
            org.json.JSONObject r0 = r10.put(r9, r8)     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Throwable -> Lcb
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> Lcb
            goto Ld6
        Lcb:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        Ld6:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Ldd
            r3 = r1
        Ldd:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Le2
            return r3
        Le2:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.VegaCacheManagerImpl.changeSourceInfo(java.lang.String, java.lang.String, com.ss.ugc.aweme.commerce.CommerceModel):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final void getShareIdFromSourceInfo(String str, String sourceInfo, String produceName) {
        InterfaceC505590JlS next;
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(produceName, "produceName");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return;
        }
        Iterator<InterfaceC505590JlS> it = this.LJI.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZIZ(produceName)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC505590JlS interfaceC505590JlS = next;
        if (interfaceC505590JlS == null) {
            return;
        }
        int iLIZ = LIZ(sourceInfo);
        if (this.LIZIZ.get(Integer.valueOf(iLIZ)) != null) {
            C0TF3 c0tf3 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadAnchorInfo(), cacheId: ");
            sb.append(iLIZ);
            sb.append(", 已有缓存");
            c0tf3.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        Boolean bool = this.LJFF.get(Integer.valueOf(iLIZ));
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            C0TF3 c0tf32 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preloadAnchorInfo(), cacheId: ");
            sb2.append(iLIZ);
            sb2.append(", 请求中");
            c0tf32.LIZJ(StringBuilderCache.release(sb2));
            return;
        }
        Map<Integer, Boolean> requestIngMap = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(requestIngMap, "requestIngMap");
        requestIngMap.put(Integer.valueOf(iLIZ), bool2);
        interfaceC505590JlS.LIZLLL(new ALambdaS999S0100000_12(this, 13), sourceInfo, iLIZ, new ALambdaS949S0100000_12(this, 50), new ALambdaS116S0101000_12(this, iLIZ, 22));
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final IVegaCacheManager.VegaAnchorInfo observeVegaAnchorLoad(String str, LifecycleOwner owner, String sourceInfo, IVegaCacheManager.LazyNotifier lazyNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        Pair<Integer, IVegaCacheManager.VegaAnchorInfo> vegaAnchorCacheInfo = getVegaAnchorCacheInfo(str, sourceInfo);
        if (vegaAnchorCacheInfo.getSecond() == null) {
            final int iIntValue = vegaAnchorCacheInfo.getFirst().intValue();
            Map<Integer, IVegaCacheManager.LazyNotifier> lazyNotifiers = this.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(lazyNotifiers, "lazyNotifiers");
            lazyNotifiers.put(Integer.valueOf(iIntValue), lazyNotifier);
            owner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0JlK
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LIZLLL.remove(Integer.valueOf(iIntValue));
                }
            });
        }
        return vegaAnchorCacheInfo.getSecond();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final List<String> observeVegaHashTagLoad(String str, LifecycleOwner owner, String sourceInfo, IVegaCacheManager.LazyVegaHashTagNotifier lazyVegaHashTahNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyVegaHashTahNotifier, "lazyVegaHashTahNotifier");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        Pair<Integer, List<String>> vegaHashTagCacheInfo = getVegaHashTagCacheInfo(str, sourceInfo);
        if (vegaHashTagCacheInfo.getSecond() == null) {
            final int iIntValue = vegaHashTagCacheInfo.getFirst().intValue();
            Map<Integer, IVegaCacheManager.LazyVegaHashTagNotifier> lazyVegaHashTahNotifiers = this.LJ;
            Intrinsics.checkNotNullExpressionValue(lazyVegaHashTahNotifiers, "lazyVegaHashTahNotifiers");
            lazyVegaHashTahNotifiers.put(Integer.valueOf(iIntValue), lazyVegaHashTahNotifier);
            owner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0JlG
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LJ.remove(Integer.valueOf(iIntValue));
                }
            });
        }
        return vegaHashTagCacheInfo.getSecond();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final void fillShareIdIfNeed(String str, String str2, LinkedHashMap<String, String> fieldmap, CommerceModel commerceModel) {
        Anchor anchor;
        String id;
        String strLJ;
        String id2;
        Anchor anchor2;
        Anchor anchor3;
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return;
        }
        InterfaceC505590JlS interfaceC505590JlS = null;
        if (commerceModel == null || (anchor = commerceModel.getAnchor()) == null || (id = anchor.getId()) == null || StringsKt__StringsKt.isBlank(id) || str2 == null) {
            return;
        }
        C505610JlU c505610JlU = this.LIZIZ.get(Integer.valueOf(LIZ(str2)));
        if (c505610JlU != null) {
            strLJ = c505610JlU.LJ();
            String strLIZLLL = c505610JlU.LIZLLL();
            if (strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL) && strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                if (commerceModel != null && (anchor3 = commerceModel.getAnchor()) != null) {
                    id2 = anchor3.getId();
                } else {
                    id2 = null;
                }
                if (Intrinsics.areEqual(id2, strLIZLLL) && commerceModel != null && (anchor2 = commerceModel.getAnchor()) != null && anchor2.getType() == AnchorBusinessType.OPEN_PLATFORM_ANCHOR.getTYPE()) {
                    fieldmap.put("open_platform_key", strLIZLLL);
                    fieldmap.put("open_platform_share_id", strLJ);
                    return;
                }
            }
        } else {
            strLJ = null;
        }
        JSONObject jSONObjectLIZJ = C0TQV.LIZJ(str2);
        if (jSONObjectLIZJ == null) {
            return;
        }
        String strOptString = jSONObjectLIZJ.optString("product");
        Iterator<InterfaceC505590JlS> it = this.LJI.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC505590JlS next = it.next();
            if (next.LIZIZ(strOptString)) {
                interfaceC505590JlS = next;
                break;
            }
        }
        InterfaceC505590JlS interfaceC505590JlS2 = interfaceC505590JlS;
        if (interfaceC505590JlS2 != null && interfaceC505590JlS2.LIZJ(commerceModel)) {
            interfaceC505590JlS2.LIZ(fieldmap, jSONObjectLIZJ, strLJ);
        }
    }
}
