package com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data;

import X.C2123808Dp;
import X.C2324091FrQ;
import X.C2324121FrT;
import X.C2324131FrU;
import X.C2324151FrW;
import X.C2324171FrY;
import X.C2324181FrZ;
import X.C2324191Fra;
import X.InterfaceC1170040gRb;
import X.InterfaceC889820Yoj;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data.BulletContainerWithDataCompat;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.xml.transform.Transformer;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BulletContainerWithDataCompat implements DynamicPatch.IBulletContainerWithData {
    public static final /* synthetic */ int LJIIJ = 0;
    public WeakReference<InterfaceC1170040gRb> LIZ;
    public C2324091FrQ LIZJ;
    public C2324171FrY LIZLLL;
    public C2324131FrU LJ;
    public C2324121FrT LJFF;
    public C2324191Fra LJI;
    public C2324181FrZ LJII;
    public final C2123808Dp LIZIZ = new C2123808Dp();
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class UpdateDataType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateDataType[] $VALUES;
        public static final UpdateDataType AI_STREAM_FINISH;
        public static final UpdateDataType COLLECT;
        public static final UpdateDataType COMMENT_DIGG;
        public static final UpdateDataType DIGG;
        public static final UpdateDataType FOLLOW;
        public static final UpdateDataType NONE;
        public static final UpdateDataType RENDER_FINISH;

        public static EnumEntries<UpdateDataType> getEntries() {
            return $ENTRIES;
        }

        public static UpdateDataType[] values() {
            return (UpdateDataType[]) $VALUES.clone();
        }

        static {
            UpdateDataType updateDataType = new UpdateDataType("FOLLOW", 0);
            FOLLOW = updateDataType;
            UpdateDataType updateDataType2 = new UpdateDataType("DIGG", 1);
            DIGG = updateDataType2;
            UpdateDataType updateDataType3 = new UpdateDataType("COMMENT_DIGG", 2);
            COMMENT_DIGG = updateDataType3;
            UpdateDataType updateDataType4 = new UpdateDataType("COLLECT", 3);
            COLLECT = updateDataType4;
            UpdateDataType updateDataType5 = new UpdateDataType("RENDER_FINISH", 4);
            RENDER_FINISH = updateDataType5;
            UpdateDataType updateDataType6 = new UpdateDataType("AI_STREAM_FINISH", 5);
            AI_STREAM_FINISH = updateDataType6;
            UpdateDataType updateDataType7 = new UpdateDataType("NONE", 6);
            NONE = updateDataType7;
            UpdateDataType[] updateDataTypeArr = {updateDataType, updateDataType2, updateDataType3, updateDataType4, updateDataType5, updateDataType6, updateDataType7};
            $VALUES = updateDataTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateDataTypeArr);
        }

        public static UpdateDataType valueOf(String str) {
            return (UpdateDataType) Enum.valueOf(UpdateDataType.class, str);
        }

        public UpdateDataType(String str, int i) {
        }
    }

    public final void LIZIZ(InterfaceC889820Yoj dynamicCardEngine) {
        InterfaceC1170040gRb interfaceC1170040gRb;
        IContextProvider provider;
        BulletContainerWithDataCompat bulletContainerWithDataCompat;
        Intrinsics.checkNotNullParameter(dynamicCardEngine, "dynamicCardEngine");
        ContextProviderFactory contextProviderFactory = dynamicCardEngine.getContextProviderFactory();
        if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(BulletContainerWithDataCompat.class)) != null && (bulletContainerWithDataCompat = (BulletContainerWithDataCompat) provider.provideInstance()) != null) {
            bulletContainerWithDataCompat.LIZ = null;
            dynamicCardEngine.LJ(bulletContainerWithDataCompat.LIZJ);
        }
        WeakReference<InterfaceC1170040gRb> weakReference = this.LIZ;
        if (weakReference != null && (interfaceC1170040gRb = weakReference.get()) != null) {
            interfaceC1170040gRb.LJ(this.LIZJ);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1FrZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1Fra, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.1FrT, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.1FrU, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.1FrY, java.lang.Object] */
    public final void LIZLLL(HashMap<String, Object> map) {
        if (map.get("user_follow") != null && this.LIZLLL == null) {
            BulletLogger.INSTANCE.printLog("Callback: register Follow", LogLevel.I, "PreserveData");
            final WeakReference weakReference = new WeakReference(this);
            ?? r1 = new C2324151FrW(weakReference) { // from class: X.1FrY
                public final String LIZJ;

                @Override // X.C2324151FrW
                public final String LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(weakReference);
                    Intrinsics.checkNotNullParameter(weakReference, "viewWithDataRef");
                    this.LIZJ = "user_follow";
                }

                @Subscribe
                public final void onEvent(FollowStatus event) {
                    BulletContainerWithDataCompat bulletContainerWithDataCompat;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (LIZIZ(event.getEnterMethod()) && (bulletContainerWithDataCompat = this.LIZ.get()) != null) {
                        HashMap map2 = new HashMap();
                        map2.put("follow_status", Float.valueOf(event.getFollowStatus()));
                        map2.put("user_id", event.getUserId());
                        bulletContainerWithDataCompat.LIZJ("user_follow", map2, false);
                    }
                }
            };
            this.LIZLLL = r1;
            EventBusWrapper.register(r1);
        }
        if (map.get("aweme_digg") != null && this.LJ == null) {
            BulletLogger.INSTANCE.printLog("Callback: register Digg", LogLevel.I, "PreserveData");
            final WeakReference weakReference2 = new WeakReference(this);
            ?? r12 = new C2324151FrW(weakReference2) { // from class: X.1FrU
                public final String LIZJ;

                @Override // X.C2324151FrW
                public final String LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(weakReference2);
                    Intrinsics.checkNotNullParameter(weakReference2, "viewWithDataRef");
                    this.LIZJ = "aweme_digg";
                }

                @Subscribe
                public final void onEvent(C21629419e5 event) {
                    String str;
                    Aweme awemeById;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.LIZ != 13 || !LIZIZ(event.LJIIL)) {
                        return;
                    }
                    Object obj = event.LIZIZ;
                    if ((obj instanceof String) && (str = (String) obj) != null && (awemeById = AwemeService.LJIJI().getAwemeById(str)) != null) {
                        int userDigg = awemeById.getUserDigg();
                        BulletContainerWithDataCompat bulletContainerWithDataCompat = this.LIZ.get();
                        if (bulletContainerWithDataCompat != null) {
                            HashMap map2 = new HashMap();
                            map2.put("digg_status", Integer.valueOf(userDigg));
                            map2.put("aweme_id", str);
                            bulletContainerWithDataCompat.LIZJ("aweme_digg", map2, false);
                        }
                    }
                }
            };
            this.LJ = r12;
            EventBusWrapper.register(r12);
        }
        if (map.get("comment_digg") != null && this.LJFF == null) {
            BulletLogger.INSTANCE.printLog("Callback: register Digg", LogLevel.I, "PreserveData");
            final WeakReference weakReference3 = new WeakReference(this);
            ?? r13 = new C2324151FrW(weakReference3) { // from class: X.1FrT
                public final String LIZJ;

                @Override // X.C2324151FrW
                public final String LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(weakReference3);
                    Intrinsics.checkNotNullParameter(weakReference3, "viewWithDataRef");
                    this.LIZJ = "comment_digg";
                }

                @Subscribe
                public final void onEvent(C1051100dLl event) {
                    Object[] objArr;
                    String str;
                    CommentEventDiggParam commentEventDiggParam;
                    BulletContainerWithDataCompat bulletContainerWithDataCompat;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.LIZ != 2) {
                        return;
                    }
                    Object obj = event.LIZIZ;
                    if ((obj instanceof Object[]) && (objArr = (Object[]) obj) != null) {
                        Object orNull = ArraysKt___ArraysKt.getOrNull(objArr, 2);
                        if (orNull instanceof String) {
                            str = (String) orNull;
                        } else {
                            str = null;
                        }
                        if (!LIZIZ(str)) {
                            return;
                        }
                        Object orNull2 = ArraysKt___ArraysKt.getOrNull(objArr, 0);
                        if (!(orNull2 instanceof String)) {
                            orNull2 = null;
                        }
                        Object orNull3 = ArraysKt___ArraysKt.getOrNull(objArr, 1);
                        if ((orNull3 instanceof CommentEventDiggParam) && (commentEventDiggParam = (CommentEventDiggParam) orNull3) != null && (bulletContainerWithDataCompat = this.LIZ.get()) != null) {
                            HashMap map2 = new HashMap();
                            map2.put("user_digged", Integer.valueOf(commentEventDiggParam.getUserDigged()));
                            String cid = commentEventDiggParam.getCid();
                            if (cid == null) {
                                cid = "";
                            }
                            map2.put("cid", cid);
                            if (orNull2 == null) {
                                orNull2 = "";
                            }
                            map2.put("aid", orNull2);
                            map2.put("digg_count", Integer.valueOf(commentEventDiggParam.getDiggCount()));
                            bulletContainerWithDataCompat.LIZJ("comment_digg", map2, false);
                        }
                    }
                }
            };
            this.LJFF = r13;
            EventBusWrapper.register(r13);
        }
        if (map.get("is_all_render_finish") != null && this.LJI == null) {
            BulletLogger.INSTANCE.printLog("Callback: register allRenderFinish", LogLevel.I, "PreserveData");
            final WeakReference weakReference4 = new WeakReference(this);
            ?? r14 = new C2324151FrW(weakReference4) { // from class: X.1Fra
                public final String LIZJ;

                @Override // X.C2324151FrW
                public final String LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(weakReference4);
                    Intrinsics.checkNotNullParameter(weakReference4, "viewWithDataRef");
                    this.LIZJ = "is_all_render_finish";
                }

                @Subscribe
                public final void onEvent(C1205180hMH event) {
                    BulletContainerWithDataCompat bulletContainerWithDataCompat;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (LIZIZ("") && (bulletContainerWithDataCompat = this.LIZ.get()) != null) {
                        bulletContainerWithDataCompat.LIZJ("is_all_render_finish", new HashMap(), true);
                    }
                }
            };
            this.LJI = r14;
            EventBusWrapper.register(r14);
        }
        if (map.get("is_ai_stream_finish") != null && this.LJII == null) {
            BulletLogger.INSTANCE.printLog("Callback: register aiStreamFinish", LogLevel.I, "PreserveData");
            final WeakReference weakReference5 = new WeakReference(this);
            ?? r15 = new C2324151FrW(weakReference5) { // from class: X.1FrZ
                public final String LIZJ;

                @Override // X.C2324151FrW
                public final String LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(weakReference5);
                    Intrinsics.checkNotNullParameter(weakReference5, "viewWithDataRef");
                    this.LIZJ = "is_ai_stream_finish";
                }

                @Subscribe
                public final void onEvent(C1205190hMI event) {
                    BulletContainerWithDataCompat bulletContainerWithDataCompat;
                    Intrinsics.checkNotNullParameter(event, "event");
                    String str = event.LIZ;
                    if (str != null && str.length() != 0 && LIZIZ("") && (bulletContainerWithDataCompat = this.LIZ.get()) != null) {
                        HashMap map2 = new HashMap();
                        map2.put("search_id", str);
                        bulletContainerWithDataCompat.LIZJ("is_ai_stream_finish", map2, true);
                    }
                }
            };
            this.LJII = r15;
            EventBusWrapper.register(r15);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1FrQ] */
    public final void LIZ(InterfaceC889820Yoj dynamicCardEngine, TemplateData templateData) {
        InterfaceC1170040gRb interfaceC1170040gRb;
        Intrinsics.checkNotNullParameter(dynamicCardEngine, "dynamicCardEngine");
        LIZIZ(dynamicCardEngine);
        this.LIZ = new WeakReference<>(dynamicCardEngine);
        if (!this.LIZIZ.LIZ.isEmpty()) {
            if (templateData != null) {
                templateData.put("preserve_data", this.LIZIZ.LIZ);
            }
            this.LJIIIIZZ.set(true);
        }
        WeakReference<InterfaceC1170040gRb> weakReference = this.LIZ;
        if (weakReference != null && (interfaceC1170040gRb = weakReference.get()) != null) {
            if (this.LIZJ == null) {
                this.LIZJ = new IAnnieXLifeCycle() { // from class: X.1FrQ
                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final String shouldRedirectImageUrl(String str) {
                        return null;
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingSetup(Map<String, Object> map) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                        Map<String, Object> pageDataByKey;
                        HashMap map;
                        HashMap<String, Object> map2;
                        AtomicBoolean atomicBoolean;
                        AtomicBoolean atomicBoolean2;
                        InterfaceC1170040gRb interfaceC1170040gRb2;
                        AtomicBoolean atomicBoolean3;
                        InterfaceC1170040gRb interfaceC1170040gRb3;
                        Integer numLIZIZ;
                        String string;
                        Integer numLIZIZ2;
                        String string2;
                        InterfaceC1170040gRb interfaceC1170040gRb4;
                        if (annieXLynxView != null && (pageDataByKey = annieXLynxView.getPageDataByKey(new String[]{"preserve_data"})) != null) {
                            BulletContainerWithDataCompat bulletContainerWithDataCompat = this.a;
                            if ((pageDataByKey instanceof HashMap) && (map = (HashMap) pageDataByKey) != null) {
                                Object obj = map.get("preserve_data");
                                if ((obj instanceof HashMap) && (map2 = (HashMap) obj) != null) {
                                    bulletContainerWithDataCompat.LIZLLL(map2);
                                    if (bulletContainerWithDataCompat.LJIIIZ.get()) {
                                        bulletContainerWithDataCompat.LJIIIZ.compareAndSet(true, false);
                                        C2123808Dp c2123808Dp = bulletContainerWithDataCompat.LIZIZ;
                                        c2123808Dp.getClass();
                                        c2123808Dp.LIZ = map2;
                                        return;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = ((ArrayList) bulletContainerWithDataCompat.LIZIZ.LIZ("user_follow", "user_id", CollectionsKt__CollectionsKt.mutableListOf("follow_status"), map2)).iterator();
                                    while (it.hasNext()) {
                                        HashMap map3 = (HashMap) it.next();
                                        BulletLogger bulletLogger = BulletLogger.INSTANCE;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Callback: diff user_follow ");
                                        sb.append(map3);
                                        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "PreserveData");
                                        Object obj2 = map3.get("follow_status");
                                        if (obj2 != null) {
                                            bulletContainerWithDataCompat.LIZIZ.getClass();
                                            Integer numLIZIZ3 = C2123808Dp.LIZIZ(obj2);
                                            if (numLIZIZ3 != null) {
                                                Object obj3 = map3.get("user_id");
                                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                                arrayList.add(new FollowStatus((String) obj3, numLIZIZ3.intValue()));
                                            }
                                        }
                                        bulletLogger.printLog("Callback: error status type", LogLevel.E, "PreserveData");
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    Iterator it2 = ((ArrayList) bulletContainerWithDataCompat.LIZIZ.LIZ("aweme_digg", "aweme_id", CollectionsKt__CollectionsKt.mutableListOf("digg_status"), map2)).iterator();
                                    while (it2.hasNext()) {
                                        HashMap map4 = (HashMap) it2.next();
                                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Callback: diff aweme_digg ");
                                        sb2.append(map4);
                                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "PreserveData");
                                        Object obj4 = map4.get("digg_status");
                                        if (obj4 != null) {
                                            bulletContainerWithDataCompat.LIZIZ.getClass();
                                            Integer numLIZIZ4 = C2123808Dp.LIZIZ(obj4);
                                            if (numLIZIZ4 != null) {
                                                linkedHashMap.put(String.valueOf(map4.get("aweme_id")), numLIZIZ4);
                                            }
                                        }
                                        bulletLogger2.printLog("Callback: error status type", LogLevel.E, "PreserveData");
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it3 = ((ArrayList) bulletContainerWithDataCompat.LIZIZ.LIZ("comment_digg", "cid", CollectionsKt__CollectionsKt.mutableListOf("user_digged", "digg_count"), map2)).iterator();
                                    while (it3.hasNext()) {
                                        HashMap map5 = (HashMap) it3.next();
                                        BulletLogger bulletLogger3 = BulletLogger.INSTANCE;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("Callback: diff comment_digg ");
                                        sb3.append(map5);
                                        bulletLogger3.printLog(StringBuilderCache.release(sb3), LogLevel.I, "PreserveData");
                                        Object obj5 = map5.get("user_digged");
                                        if (obj5 != null) {
                                            bulletContainerWithDataCompat.LIZIZ.getClass();
                                            numLIZIZ = C2123808Dp.LIZIZ(obj5);
                                        } else {
                                            numLIZIZ = null;
                                        }
                                        Object obj6 = map5.get("cid");
                                        if (obj6 != null) {
                                            string = obj6.toString();
                                        } else {
                                            string = null;
                                        }
                                        Object obj7 = map5.get("digg_count");
                                        if (obj7 != null) {
                                            bulletContainerWithDataCompat.LIZIZ.getClass();
                                            numLIZIZ2 = C2123808Dp.LIZIZ(obj7);
                                        } else {
                                            numLIZIZ2 = null;
                                        }
                                        Object obj8 = map5.get("aid");
                                        if (obj8 != null) {
                                            string2 = obj8.toString();
                                        } else {
                                            string2 = null;
                                        }
                                        if (numLIZIZ != null && numLIZIZ2 != null) {
                                            CommentEventDiggParam commentEventDiggParam = new CommentEventDiggParam(string, numLIZIZ2.intValue(), numLIZIZ.intValue());
                                            Object[] objArr = new Object[3];
                                            objArr[0] = string2;
                                            objArr[1] = commentEventDiggParam;
                                            WeakReference<InterfaceC1170040gRb> weakReference2 = bulletContainerWithDataCompat.LIZ;
                                            if (weakReference2 != null) {
                                                interfaceC1170040gRb4 = weakReference2.get();
                                            } else {
                                                interfaceC1170040gRb4 = null;
                                            }
                                            objArr[2] = String.valueOf(interfaceC1170040gRb4);
                                            arrayList2.add(new C1051100dLl(2, objArr));
                                        } else {
                                            bulletLogger3.printLog("Callback: error status type", LogLevel.E, "PreserveData");
                                        }
                                    }
                                    C2123808Dp c2123808Dp2 = bulletContainerWithDataCompat.LIZIZ;
                                    c2123808Dp2.getClass();
                                    c2123808Dp2.LIZ = map2;
                                    Iterator it4 = arrayList.iterator();
                                    while (it4.hasNext()) {
                                        FollowStatus followStatus = (FollowStatus) it4.next();
                                        C2324171FrY c2324171FrY = bulletContainerWithDataCompat.LIZLLL;
                                        if (c2324171FrY != null && (atomicBoolean3 = c2324171FrY.LIZIZ) != null && atomicBoolean3.compareAndSet(false, true)) {
                                            BulletLogger.INSTANCE.printLog("Callback: EventBus post", LogLevel.I, "PreserveData");
                                            WeakReference<InterfaceC1170040gRb> weakReference3 = bulletContainerWithDataCompat.LIZ;
                                            if (weakReference3 != null) {
                                                interfaceC1170040gRb3 = weakReference3.get();
                                            } else {
                                                interfaceC1170040gRb3 = null;
                                            }
                                            followStatus.setEnterMethod(String.valueOf(interfaceC1170040gRb3));
                                            EventBusWrapper.post(followStatus);
                                        } else {
                                            BulletLogger.INSTANCE.printLog("Callback: twice onDataChanged callback, skip", LogLevel.I, "PreserveData");
                                        }
                                    }
                                    for (String str : linkedHashMap.keySet()) {
                                        C2324131FrU c2324131FrU = bulletContainerWithDataCompat.LJ;
                                        if (c2324131FrU != null && (atomicBoolean2 = c2324131FrU.LIZIZ) != null && atomicBoolean2.compareAndSet(false, true)) {
                                            BulletLogger.INSTANCE.printLog("Callback: EventBus post", LogLevel.I, "PreserveData");
                                            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                                            Object obj9 = linkedHashMap.get(str);
                                            Intrinsics.checkNotNull(obj9);
                                            iAwemeServiceLJIJI.LIZJ(((Number) obj9).intValue(), str);
                                            C21629419e5 c21629419e5 = new C21629419e5(13, str);
                                            WeakReference<InterfaceC1170040gRb> weakReference4 = bulletContainerWithDataCompat.LIZ;
                                            if (weakReference4 != null) {
                                                interfaceC1170040gRb2 = weakReference4.get();
                                            } else {
                                                interfaceC1170040gRb2 = null;
                                            }
                                            c21629419e5.LJIIL = String.valueOf(interfaceC1170040gRb2);
                                            EventBusWrapper.post(c21629419e5);
                                        } else {
                                            BulletLogger.INSTANCE.printLog("Callback: twice onDataChanged callback, skip", LogLevel.I, "PreserveData");
                                        }
                                    }
                                    Iterator it5 = arrayList2.iterator();
                                    while (it5.hasNext()) {
                                        Object next = it5.next();
                                        C2324121FrT c2324121FrT = bulletContainerWithDataCompat.LJFF;
                                        if (c2324121FrT != null && (atomicBoolean = c2324121FrT.LIZIZ) != null && atomicBoolean.compareAndSet(false, true)) {
                                            BulletLogger.INSTANCE.printLog("Callback: EventBus post", LogLevel.I, "PreserveData");
                                            EventBusWrapper.post(next);
                                        } else {
                                            BulletLogger.INSTANCE.printLog("Callback: twice onDataChanged callback, skip", LogLevel.I, "PreserveData");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFail(Uri uri, Throwable th) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, th);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateReady(String str, boolean z) {
                        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                        Map<String, Object> pageDataByKey;
                        HashMap<String, Object> map;
                        if (annieXLynxView != null && (pageDataByKey = annieXLynxView.getPageDataByKey(new String[]{"preserve_data"})) != null) {
                            BulletContainerWithDataCompat bulletContainerWithDataCompat = this.a;
                            Object obj = pageDataByKey.get("preserve_data");
                            if ((obj instanceof HashMap) && (map = (HashMap) obj) != null) {
                                bulletContainerWithDataCompat.LIZLLL(map);
                                if (bulletContainerWithDataCompat.LIZIZ.LIZ.isEmpty()) {
                                    C2123808Dp c2123808Dp = bulletContainerWithDataCompat.LIZIZ;
                                    c2123808Dp.getClass();
                                    c2123808Dp.LIZ = map;
                                }
                            }
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onModuleMethodInvoked(String str, String str2, int i) {
                        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
                    }
                };
            }
            C2324091FrQ c2324091FrQ = this.LIZJ;
            Intrinsics.checkNotNull(c2324091FrQ);
            dynamicCardEngine.LJIILIIL(c2324091FrQ);
            ContextProviderFactory contextProviderFactory = interfaceC1170040gRb.getContextProviderFactory();
            if (contextProviderFactory != null) {
                contextProviderFactory.registerWeakHolder(BulletContainerWithDataCompat.class, this);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r10, java.util.HashMap r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data.BulletContainerWithDataCompat.LIZJ(java.lang.String, java.util.HashMap, boolean):void");
    }
}
