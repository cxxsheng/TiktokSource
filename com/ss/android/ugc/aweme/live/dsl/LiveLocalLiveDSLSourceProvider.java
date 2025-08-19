package com.ss.android.ugc.aweme.live.dsl;

import X.C1532150pre;
import X.C1FAD;
import X.C1FAE;
import X.C509850JsK;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.gaiax.data.assets.GXBinParser;
import com.alibaba.gaiax.template.GXTemplate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live.dsl.GeckoBinarySource;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.live.dsl.TemplateLoader;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateInfoSource;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class LiveLocalLiveDSLSourceProvider {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"live_life_shelf_item", "live_life_expound_card"});
    public static final List<C1FAD> LIZIZ = new ArrayList();

    public static String LIZJ() {
        String string;
        C1532150pre c1532150pre = C1532150pre.LJ;
        c1532150pre.getClass();
        Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), "live_local_life_shelf_components");
        if (latestChannelVersion != null && (string = latestChannelVersion.toString()) != null) {
            return string;
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    public static String LIZIZ(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        String channelPath = GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), "live_local_life_shelf_components");
        if (TextUtils.isEmpty(channelPath)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(channelPath);
        sb.append("/gaiaX_resource/");
        sb.append(templateId);
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            return null;
        }
        return file.getAbsolutePath();
    }

    public static String LIZ(String oriTemplateId) {
        Intrinsics.checkNotNullParameter(oriTemplateId, "oriTemplateId");
        LiveLocalLifeUtil.LIZ.getClass();
        Object objLIZIZ = LiveLocalLifeUtil.LIZIZ(oriTemplateId);
        if (objLIZIZ instanceof String) {
            String strLIZIZ = LIZIZ((String) objLIZIZ);
            if (strLIZIZ == null || !new File(strLIZIZ).exists()) {
                objLIZIZ = oriTemplateId;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ori_id ");
            sb.append(oriTemplateId);
            sb.append(", final_id ");
            String str = (String) objLIZIZ;
            sb.append(str);
            ALog.d("LiveLocalLiveDSLSourceProvider", StringBuilderCache.release(sb));
            return str;
        }
        return oriTemplateId;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1FAE] */
    public static void LIZLLL(Context context) {
        MutableLiveData<List<C1FAD>> mutableLiveData;
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> list = LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((String) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Iterator it3 = ((ArrayList) LIZIZ).iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (Intrinsics.areEqual(((C1FAD) next).LIZ, next2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1FAD c1fad = (C1FAD) next;
            if (c1fad == null || !c1fad.LIZJ || !Intrinsics.areEqual(c1fad.LIZIZ, LIZJ())) {
                arrayList2.add(next2);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id list ");
        sb.append(arrayList2);
        ALog.i("LiveLocalLiveDSLSourceProvider", StringBuilderCache.release(sb));
        boolean z = TemplateLoader.LIZ;
        if (TemplateLoader.LIZ || arrayList2.isEmpty()) {
            mutableLiveData = TemplateLoader.LIZIZ;
        } else {
            C1FAE c1fae = TemplateLoader.LIZJ;
            if (c1fae != null) {
                QmiHandler.removeCallbacks2((Handler) TemplateLoader.LIZLLL.getValue(), c1fae);
            }
            TemplateLoader.LIZIZ = new MutableLiveData<>();
            TemplateLoader.LIZJ = new Runnable() { // from class: X.1FAE
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2 = TemplateLoader.LIZ;
                    TemplateLoader.LIZ = true;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it4 = arrayList2.iterator();
                    while (true) {
                        boolean z3 = false;
                        if (!it4.hasNext()) {
                            break;
                        }
                        final String str = (String) it4.next();
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = GeckoXAdapter.INVALID_BUCKET_ID;
                        try {
                            String strLIZIZ = LiveLocalLiveDSLSourceProvider.LIZIZ(str);
                            if (strLIZIZ != null) {
                                objectRef.element = LiveLocalLiveDSLSourceProvider.LIZJ();
                                final JSONObject rVar = GXBinParser.INSTANCE.parser(new File(strLIZIZ));
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Fm3
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Lazy<GeckoBinarySource> lazy = GeckoBinarySource.LIZLLL;
                                        GeckoBinarySource geckoBinarySourceLIZ = C2320771Fm4.LIZ();
                                        String templateId = str;
                                        String version = objectRef.element;
                                        JSONObject data = rVar;
                                        geckoBinarySourceLIZ.getClass();
                                        Intrinsics.checkNotNullParameter(templateId, "templateId");
                                        Intrinsics.checkNotNullParameter(version, "version");
                                        Intrinsics.checkNotNullParameter(data, "data");
                                        String strOptString = data.optString("layer");
                                        String strOptString2 = data.optString("css");
                                        String strOptString3 = data.optString("databinding");
                                        String strOptString4 = data.optString("js");
                                        ConcurrentHashMap<String, GXTemplate> concurrentHashMap = geckoBinarySourceLIZ.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(templateId);
                                        sb2.append(version);
                                        String strRelease = StringBuilderCache.release(sb2);
                                        Intrinsics.checkNotNull(strOptString);
                                        Intrinsics.checkNotNull(strOptString2);
                                        Intrinsics.checkNotNull(strOptString3);
                                        Intrinsics.checkNotNull(strOptString4);
                                        concurrentHashMap.put(strRelease, new GXTemplate(templateId, "live_life_templates", version, strOptString, strOptString2, strOptString3, strOptString4));
                                        C2320741Fm1 c2320741Fm1 = (C2320741Fm1) geckoBinarySourceLIZ.LIZJ.getValue();
                                        c2320741Fm1.getClass();
                                        IGXEngineTemplateInfoSource iGXEngineTemplateInfoSource = c2320741Fm1.LIZ;
                                        if (iGXEngineTemplateInfoSource != null) {
                                            iGXEngineTemplateInfoSource.LIZ(templateId);
                                        }
                                        ConcurrentHashMap<String, GXTemplate> concurrentHashMap2 = geckoBinarySourceLIZ.LIZ;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(templateId);
                                        sb3.append(version);
                                        if (concurrentHashMap2.get(StringBuilderCache.release(sb3)) == null) {
                                            Iterator it5 = ((ArrayList) geckoBinarySourceLIZ.LIZIZ).iterator();
                                            while (it5.hasNext()) {
                                                ((InterfaceC2320781Fm5) it5.next()).LIZ(templateId, version, data);
                                            }
                                        } else {
                                            Iterator it6 = ((ArrayList) geckoBinarySourceLIZ.LIZIZ).iterator();
                                            while (it6.hasNext()) {
                                                ((InterfaceC2320781Fm5) it6.next()).LIZIZ(templateId, version, data);
                                            }
                                        }
                                    }
                                });
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("加载 ");
                                sb2.append(str);
                                sb2.append(" 完成 version:");
                                sb2.append((String) objectRef.element);
                                ALog.i("TemplateLoader", StringBuilderCache.release(sb2));
                                z3 = true;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.dsl.TemplateLoader$startLoad$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("模板文件加载异常 ");
                            sb3.append(str);
                            sb3.append(" version:");
                            sb3.append((String) objectRef.element);
                            ALog.e("TemplateLoader", StringBuilderCache.release(sb3), e);
                            C2340401Gcd.LIZ("live_life_dsl_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-87"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                        }
                        arrayList3.add(new C1FAD(str, (String) objectRef.element, z3));
                    }
                    boolean z4 = TemplateLoader.LIZ;
                    TemplateLoader.LIZ = false;
                    MutableLiveData<List<C1FAD>> mutableLiveData2 = TemplateLoader.LIZIZ;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(arrayList3);
                    }
                    TemplateLoader.LIZIZ = null;
                }
            };
            Handler handler = (Handler) TemplateLoader.LIZLLL.getValue();
            C1FAE c1fae2 = TemplateLoader.LIZJ;
            Intrinsics.checkNotNull(c1fae2);
            handler.post(c1fae2);
            mutableLiveData = TemplateLoader.LIZIZ;
        }
        if (mutableLiveData != null) {
            mutableLiveData.observeForever(new C509850JsK(AFLambdaS410S0000000_50.get$arr$(68)));
        }
    }
}
