package com.bytedance.bdp.app.miniapp.business.smartclient;

import X.C471700IUz;
import X.C474670Icg;
import X.C474830Icw;
import X.C474840Icx;
import X.C474850Icy;
import X.C474880Id1;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.webkit.ValueCallback;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.business.smartclient.PageFeatures;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.camera.QRCodeDecoder;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS19S2300000_11;
import kotlin.jvm.internal.ALambdaS48S1400000_11;
import kotlin.jvm.internal.ALambdaS50S0310000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS75S0200100_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FeatureCenterServiceImpl implements FeatureCenterService {
    public C474840Icx c;
    public final ReentrantReadWriteLock.ReadLock j;
    public final ReentrantReadWriteLock.WriteLock k;
    public final ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, LinkedList<ValueCallback<String>>> b = new ConcurrentHashMap<>();
    public final SimpleLruCache<String, String> d = new SimpleLruCache<>(10, true);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(72));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 57));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 56));
    public final Lazy h = LazyKt__LazyJVMKt.lazy((FeatureCenterServiceImpl$spNativeComponentList$2) new Function0<ArrayList<String>>() { // from class: com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterServiceImpl$spNativeComponentList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() throws JSONException {
            JSONArray jSONArrayOptJSONArray;
            String str;
            ArrayList<String> arrayList = new ArrayList<>();
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
            if (settings != null && (jSONArrayOptJSONArray = settings.optJSONArray("native_component_list")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArrayOptJSONArray.get(i);
                    if ((obj instanceof String) && (str = (String) obj) != null && (!StringsKt__StringsKt.isBlank(str))) {
                        arrayList.add(str);
                    }
                }
            }
            return arrayList;
        }
    });
    public final PageFeatures i = new PageFeatures();

    public FeatureCenterServiceImpl() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.j = reentrantReadWriteLock.readLock();
        this.k = reentrantReadWriteLock.writeLock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList, java.util.List] */
    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final C474830Icw getPageContent(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z || str.length() < 200) {
            return null;
        }
        String strReplace = new Regex("\\\\u003C").replace(str, "<");
        String strReplace2 = new Regex("<(([^<>\"]|\"[^\"]*\")+)>").replace(strReplace, "<>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('>');
        sb.append(strReplace2);
        sb.append('<');
        String strRelease = StringBuilderCache.release(sb);
        ArrayList arrayList = new ArrayList();
        Iterator it = Regex.findAll$default(new Regex("(?<=>)([^<>]+)(?=<)"), strRelease, 0, 2, null).iterator();
        while (it.hasNext()) {
            String value = ((MatchResult) it.next()).getValue();
            if (value.length() > 0) {
                arrayList.add(value);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        Regex regex = new Regex("\\d\\d:\\d\\d");
        if (arrayList.size() > 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (str2.length() != 0 && !regex.matches(str2)) {
                    sb2.append(new Regex("[ ,\r\n\"]|\\\\n").replace(str2, ""));
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "innerTextResultBuilder.toString()");
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("?from", "?imageView", "?x-oss", "?x-expires", "?auth_key", "?sign", "?imageMogr2", "?fpp.ver", "?imageslim", "?watermark");
        ArrayList arrayList2 = new ArrayList();
        for (MatchResult matchResult : Regex.findAll$default(new Regex("(?<=&quot;|\"|')([a-zA-Z:]*?(https?|ftp|file)+:\\/\\/[\\u4e00-\\u9fa5-A-Za-z0-9\\+#\\?\\/%=~_\\|:,\\.;\\\\]+[\\u4e00-\\u9fa5-A-Za-z0-9\\+#\\?/%=~_\\|])"), strReplace, 0, 2, null)) {
            if (matchResult.getGroupValues().size() >= 2) {
                arrayList2.add(matchResult.getGroupValues().get(1));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = Regex.findAll$default(new Regex("(?<=url\\(&quot;)([\\u4e00-\\u9fa5-A-Za-z0-9\\+#\\?\\/%=~_\\|:,\\.;\\\\]+[\\u4e00-\\u9fa5-A-Za-z0-9\\+#\\?/%=~_\\|])"), strReplace, 0, 2, null).iterator();
        while (it3.hasNext()) {
            String value2 = ((MatchResult) it3.next()).getValue();
            if (value2.length() > 0 && !Intrinsics.areEqual(value2, "undefined")) {
                arrayList3.add(value2);
            }
        }
        arrayList2.addAll(arrayList3);
        ?? arrayList4 = new ArrayList();
        if (!arrayList2.isEmpty()) {
            for (?? First : CollectionsKt___CollectionsKt.toSet(arrayList2)) {
                if (StringsKt__StringsKt.contains$default((CharSequence) First, (CharSequence) "?", false, 2, (Object) null)) {
                    Iterator it4 = arrayListArrayListOf.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        String invalidKey = (String) it4.next();
                        Intrinsics.checkNotNullExpressionValue(invalidKey, "invalidKey");
                        if (StringsKt__StringsKt.contains$default((CharSequence) First, (CharSequence) invalidKey, false, 2, (Object) null)) {
                            First = CollectionsKt___CollectionsKt.first((List<? extends ??>) StringsKt__StringsKt.split$default((CharSequence) First, new char[]{'?'}, false, 0, 6, (Object) null));
                            break;
                        }
                    }
                }
                if (!arrayList4.contains(First)) {
                    arrayList4.add(First);
                }
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList4);
        return new C474830Icw(string, arrayList4);
    }

    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final C474670Icg syncDecodeQRCodeWithCache(Bitmap bitmap) {
        String strSyncDecodeQRCode;
        Integer numValueOf;
        Integer numValueOf2;
        Object objValueOf = null;
        if (bitmap == null) {
            return null;
        }
        this.j.lock();
        try {
            C474840Icx c474840Icx = this.c;
            if (c474840Icx != null && c474840Icx.LIZ == bitmap.hashCode()) {
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("「qrCode」hit cache. result:\n");
                C474840Icx c474840Icx2 = this.c;
                if (c474840Icx2 != null) {
                    numValueOf2 = Integer.valueOf(c474840Icx2.LIZ);
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" = ");
                C474840Icx c474840Icx3 = this.c;
                if (c474840Icx3 != null) {
                    objValueOf = c474840Icx3.LIZIZ;
                }
                sb.append(objValueOf);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("FeatureCenterService", objArr);
                return c474840Icx.LIZIZ;
            }
            this.j.unlock();
            this.k.lock();
            try {
                C474840Icx c474840Icx4 = this.c;
                if (c474840Icx4 != null && c474840Icx4.LIZ == bitmap.hashCode()) {
                    Object[] objArr2 = new Object[1];
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("「qrCode」hit cache. result:\n");
                    C474840Icx c474840Icx5 = this.c;
                    if (c474840Icx5 != null) {
                        numValueOf = Integer.valueOf(c474840Icx5.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(" = ");
                    C474840Icx c474840Icx6 = this.c;
                    if (c474840Icx6 != null) {
                        objValueOf = c474840Icx6.LIZIZ;
                    }
                    sb2.append(objValueOf);
                    objArr2[0] = StringBuilderCache.release(sb2);
                    BdpLogger.i("FeatureCenterService", objArr2);
                    return c474840Icx4.LIZIZ;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (((Boolean) this.f.getValue()).booleanValue()) {
                    strSyncDecodeQRCode = ((BdpQRDecodeService) BdpManager.getInst().getService(BdpQRDecodeService.class)).decode(bitmap);
                } else {
                    strSyncDecodeQRCode = QRCodeDecoder.syncDecodeQRCode(bitmap);
                }
                C474670Icg c474670Icg = new C474670Icg(strSyncDecodeQRCode, System.currentTimeMillis() - jCurrentTimeMillis);
                this.c = new C474840Icx(bitmap.hashCode(), new C474670Icg(strSyncDecodeQRCode, -1L));
                Object[] objArr3 = new Object[1];
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("「qrCode」miss cache. result:\n");
                C474840Icx c474840Icx7 = this.c;
                if (c474840Icx7 != null) {
                    objValueOf = Integer.valueOf(c474840Icx7.LIZ);
                }
                sb3.append(objValueOf);
                sb3.append(" = ");
                sb3.append(c474670Icg);
                objArr3[0] = StringBuilderCache.release(sb3);
                BdpLogger.i("FeatureCenterService", objArr3);
                return c474670Icg;
            } finally {
                this.k.unlock();
            }
        } finally {
            this.j.unlock();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final void onViewResume(MiniAppContext appContext, AppbrandSinglePage page) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(page, "page");
        LIZ(appContext, page);
    }

    public final void LIZIZ(String str, String str2) {
        List<ValueCallback> list;
        this.a.put(str, str2);
        LinkedList<ValueCallback<String>> linkedList = this.b.get(str);
        if (linkedList != null && (list = CollectionsKt___CollectionsKt.toList(linkedList)) != null) {
            for (ValueCallback valueCallback : list) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(str2);
                }
            }
        }
        LinkedList<ValueCallback<String>> linkedList2 = this.b.get(str);
        if (linkedList2 != null) {
            linkedList2.clear();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final PageFeatures.PageFeature getFeatureForPage(String str, int i) {
        PageFeatures.PageFeature pageFeature;
        PageFeatures pageFeatures = this.i;
        pageFeatures.getClass();
        PageFeatures.PageFeature pageFeature2 = new PageFeatures.PageFeature(false, false, false, false);
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (pageFeature = pageFeatures.LIZ.get(new PageFeatures.PageKey(str, i))) != null) {
            return pageFeature;
        }
        return pageFeature2;
    }

    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final void onViewDestroy(MiniAppContext appContext, AppbrandSinglePage page) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(page, "page");
        PageFeatures pageFeatures = this.i;
        String appId = appContext.getAppInfo().getAppId();
        int webId = page.getWebId();
        pageFeatures.getClass();
        if (appId != null && !StringsKt__StringsKt.isBlank(appId)) {
            pageFeatures.LIZ.remove(new PageFeatures.PageKey(appId, webId));
        }
        LIZ(appContext, page);
    }

    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final void updatePageFeatures(PageFeatures.PageKey pageKey, PageFeatures.PageFeature pageFeature) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(pageFeature, "pageFeature");
        PageFeatures pageFeatures = this.i;
        pageFeatures.getClass();
        BdpLogger.d("PageFeatures", "准备更新:", pageKey, pageFeature);
        pageFeatures.LIZ.putIfAbsent(pageKey, pageFeature);
        BdpLogger.d("PageFeatures", "完成更新:", pageFeatures.LIZ.get(pageKey));
    }

    public final void LIZ(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(miniAppContext.getAppInfo().getAppId());
        sb.append(appbrandSinglePage.getPageUrl());
        String strRelease = StringBuilderCache.release(sb);
        Iterator<Map.Entry<String, String>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) it.next().getKey(), (CharSequence) strRelease, false, 2, (Object) null)) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final Chain<String> getWebviewUrl(MiniAppContext appContext, String pageId, AppbrandSinglePage page) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(page, "page");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = this.d.get(pageId);
        objectRef.element = r0;
        CharSequence charSequence = (CharSequence) r0;
        if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
            return Chain.Companion.simple(objectRef.element);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        return chainCreate.map(new ALambdaS48S1400000_11(page, (AppbrandSinglePage) this, (FeatureCenterServiceImpl) pageId, (String) objectRef, (Ref.ObjectRef<String>) appContext, (MiniAppContext) 0));
    }

    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final Chain<C474850Icy> getPageHash(MiniAppContext appContext, AppbrandSinglePage page, boolean z, FeatureCenterService.Timing type) {
        boolean z2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C474880Id1.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                z2 = ((C471700IUz) this.g.getValue()).LIZIZ;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            z2 = ((C471700IUz) this.g.getValue()).LIZ;
        }
        if (!z2) {
            return Chain.Companion.simple(null);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        Chain map = chainCreate.map(new ALambdaS587S0200000_11(appContext, this, 35)).map(new ALambdaS50S0310000_11(this, appContext, page, z, 1));
        map.postOnLogic(0L);
        return map.map(new ALambdaS75S0200100_11(this, (FeatureCenterServiceImpl) jElapsedRealtime, (long) objectRef, (Ref.ObjectRef<C474850Icy>) 3)).certain(new ALambdaS998S0100000_11(objectRef, (Ref.ObjectRef<C474850Icy>) 7));
    }

    @Override // com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService
    public final void getScriptFeature(MiniAppContext appContext, AppbrandSinglePage page, String script, ValueCallback<String> resultCallback, boolean z) {
        boolean z2;
        LinkedList<ValueCallback<String>> linkedListPutIfAbsent;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appContext.getAppInfo().getAppId());
        sb.append(page.getPageUrl());
        sb.append(script);
        String strRelease = StringBuilderCache.release(sb);
        String str = this.a.get(strRelease);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && z) {
            BdpLogger.i("FeatureCenterService", "ScriptFeature 命中缓存");
            resultCallback.onReceiveValue(str);
            return;
        }
        ConcurrentHashMap<String, LinkedList<ValueCallback<String>>> concurrentHashMap = this.b;
        LinkedList<ValueCallback<String>> linkedList = concurrentHashMap.get(strRelease);
        if (linkedList == null && (linkedListPutIfAbsent = concurrentHashMap.putIfAbsent(strRelease, (linkedList = new LinkedList<>()))) != null) {
            linkedList = linkedListPutIfAbsent;
        }
        LinkedList<ValueCallback<String>> cacheListener = linkedList;
        Intrinsics.checkNotNullExpressionValue(cacheListener, "cacheListener");
        Integer numValueOf = null;
        if (!cacheListener.isEmpty()) {
            cacheListener.add(resultCallback);
            Object[] objArr = new Object[1];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ScriptFeature 缓存为空且监听队列非空。增添后队列长度 = ");
            LinkedList<ValueCallback<String>> linkedList2 = this.b.get(strRelease);
            if (linkedList2 != null) {
                numValueOf = Integer.valueOf(linkedList2.size());
            }
            sb2.append(numValueOf);
            objArr[0] = StringBuilderCache.release(sb2);
            BdpLogger.i("FeatureCenterService", objArr);
            return;
        }
        cacheListener.add(resultCallback);
        Object[] objArr2 = new Object[1];
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ScriptFeature 缓存为空且当前监听队列为空。增添后队列长度 = ");
        LinkedList<ValueCallback<String>> linkedList3 = this.b.get(strRelease);
        if (linkedList3 != null) {
            numValueOf = Integer.valueOf(linkedList3.size());
        }
        sb3.append(numValueOf);
        objArr2[0] = StringBuilderCache.release(sb3);
        BdpLogger.i("FeatureCenterService", objArr2);
        BdpPool.runOnMain(new ALambdaS19S2300000_11(page, appContext, script, this, strRelease, 0));
    }
}
