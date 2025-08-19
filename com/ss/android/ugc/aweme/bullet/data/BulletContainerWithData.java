package com.ss.android.ugc.aweme.bullet.data;

import X.C1051100dLl;
import X.C21629419e5;
import X.C2324101FrR;
import X.C2324111FrS;
import X.C2324141FrV;
import X.C2324161FrX;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData;
import com.ss.android.ugc.aweme.bullet.settings.PreserveDataOptimizeSwitch;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes47.dex */
public final class BulletContainerWithData implements DynamicPatch.IBulletContainerWithData {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public WeakReference<BulletContainerView> LIZ;
    public final PreserveDataManager LIZIZ;
    public BulletContainerWithData$bindView$1$1 LIZJ;
    public C2324161FrX LIZLLL;
    public C2324101FrR LJ;
    public C2324111FrS LJFF;
    public final AtomicBoolean LJI;
    public final AtomicBoolean LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class UpdateDataType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateDataType[] $VALUES;
        public static final UpdateDataType COLLECT;
        public static final UpdateDataType COMMENT_DIGG;
        public static final UpdateDataType DIGG;
        public static final UpdateDataType FOLLOW;
        public static final UpdateDataType NONE;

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
            UpdateDataType updateDataType5 = new UpdateDataType("NONE", 4);
            NONE = updateDataType5;
            UpdateDataType[] updateDataTypeArr = {updateDataType, updateDataType2, updateDataType3, updateDataType4, updateDataType5};
            $VALUES = updateDataTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateDataTypeArr);
        }

        public static UpdateDataType valueOf(String str) {
            return (UpdateDataType) Enum.valueOf(UpdateDataType.class, str);
        }

        public UpdateDataType(String str, int i) {
        }
    }

    public BulletContainerWithData() {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Init ");
        sb.append(this);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "PreserveData");
        this.LIZIZ = new PreserveDataManager();
        this.LJI = new AtomicBoolean(false);
        this.LJII = new AtomicBoolean(false);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1FrS, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1FrR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.1FrX, java.lang.Object] */
    public final void LIZIZ(HashMap<String, Object> map) {
        if (map.get("user_follow") != null && this.LIZLLL == null) {
            BulletLogger.INSTANCE.printLog("Callback: register Follow", LogLevel.I, "PreserveData");
            final WeakReference weakReference = new WeakReference(this);
            ?? r1 = new C2324141FrV(weakReference) { // from class: X.1FrX
                public final String LIZJ;

                @Override // X.C2324141FrV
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
                    BulletContainerWithData bulletContainerWithData;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (LIZIZ(event.getEnterMethod()) && (bulletContainerWithData = this.LIZ.get()) != null) {
                        HashMap map2 = new HashMap();
                        map2.put("follow_status", Float.valueOf(event.getFollowStatus()));
                        map2.put("user_id", event.getUserId());
                        bulletContainerWithData.LIZ("user_follow", map2);
                    }
                }
            };
            this.LIZLLL = r1;
            EventBusWrapper.register(r1);
        }
        if (map.get("aweme_digg") != null && this.LJ == null) {
            BulletLogger.INSTANCE.printLog("Callback: register Digg", LogLevel.I, "PreserveData");
            final WeakReference weakReference2 = new WeakReference(this);
            ?? r12 = new C2324141FrV(weakReference2) { // from class: X.1FrR
                public final String LIZJ;

                @Override // X.C2324141FrV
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
                        BulletContainerWithData bulletContainerWithData = this.LIZ.get();
                        if (bulletContainerWithData != null) {
                            HashMap map2 = new HashMap();
                            map2.put("digg_status", Integer.valueOf(userDigg));
                            map2.put("aweme_id", str);
                            bulletContainerWithData.LIZ("aweme_digg", map2);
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
            ?? r13 = new C2324141FrV(weakReference3) { // from class: X.1FrS
                public final String LIZJ;

                @Override // X.C2324141FrV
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
                    BulletContainerWithData bulletContainerWithData;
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
                        if ((orNull3 instanceof CommentEventDiggParam) && (commentEventDiggParam = (CommentEventDiggParam) orNull3) != null && (bulletContainerWithData = this.LIZ.get()) != null) {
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
                            bulletContainerWithData.LIZ("comment_digg", map2);
                        }
                    }
                }
            };
            this.LJFF = r13;
            EventBusWrapper.register(r13);
        }
    }

    public final void clearSubscriberWhenBind(BulletContainerView newView) {
        BulletContainerView bulletContainerView;
        BulletContainerWithData bulletContainerWithData;
        Intrinsics.checkNotNullParameter(newView, "newView");
        IContextProvider provider = newView.getProviderFactory().getProvider(BulletContainerWithData.class);
        if (provider != null && (bulletContainerWithData = (BulletContainerWithData) provider.provideInstance()) != null) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bind: oldWithData unregister View ");
            sb.append(bulletContainerWithData);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "PreserveData");
            bulletContainerWithData.LIZ = null;
            newView.removeLifeCycleListener(bulletContainerWithData.LIZJ);
        }
        WeakReference<BulletContainerView> weakReference = this.LIZ;
        if (weakReference != null && (bulletContainerView = weakReference.get()) != null) {
            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Bind: oldView unregister Callback ");
            sb2.append(bulletContainerView);
            bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "PreserveData");
            bulletContainerView.removeLifeCycleListener(this.LIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r9, java.util.HashMap r10) {
        /*
            r8 = this;
            int r1 = r9.hashCode()
            r0 = -1354456931(0xffffffffaf44a09d, float:-1.7883157E-10)
            java.lang.String r5 = "comment_digg"
            java.lang.String r7 = "user_follow"
            java.lang.String r6 = "aweme_digg"
            if (r1 == r0) goto Ld2
            r0 = -527007067(0xffffffffe09682a5, float:-8.67633E19)
            if (r1 == r0) goto Lc8
            r0 = 795146757(0x2f64fa05, float:2.0825304E-10)
            if (r1 != r0) goto Ldc
            boolean r0 = r9.equals(r5)
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData$UpdateDataType r0 = com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData.UpdateDataType.COMMENT_DIGG
        L21:
            int[] r1 = X.C0UO8.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r4 = 0
            r3 = 1
            if (r1 == r3) goto Lb4
            r0 = 2
            if (r1 == r0) goto La1
            r0 = 3
            if (r1 == r0) goto L8c
            r6 = 0
        L34:
            com.bytedance.ies.bullet.service.base.BulletLogger r5 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Broadcast: diff "
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = ", data "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r2 = r1.toString()
            java.lang.String r1 = "PreserveData"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r5.printLog(r2, r0, r1)
            if (r6 == 0) goto L8b
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.LJII
            boolean r0 = r0.compareAndSet(r4, r3)
            if (r0 == 0) goto Le0
            java.lang.String r2 = "Broadcast: invoke LynxView updateData"
            java.lang.String r1 = "PreserveData"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r5.printLog(r2, r0, r1)
            java.lang.ref.WeakReference<com.bytedance.ies.bullet.ui.common.BulletContainerView> r0 = r8.LIZ
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r0.get()
            com.bytedance.ies.bullet.ui.common.BulletCardView r0 = (com.bytedance.ies.bullet.ui.common.BulletCardView) r0
            if (r0 == 0) goto L8b
            com.bytedance.ies.bullet.service.base.IKitViewService r3 = r0.getKitView()
            if (r3 == 0) goto L8b
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.ss.android.ugc.aweme.bullet.data.PreserveDataManager r0 = r8.LIZIZ
            java.util.HashMap r1 = r0.getData()
            java.lang.String r0 = "preserve_data"
            r2.put(r0, r1)
            r3.updateData(r2)
        L8b:
            return
        L8c:
            com.ss.android.ugc.aweme.bullet.data.PreserveDataManager r2 = r8.LIZIZ
            java.lang.String r1 = "user_digged"
            java.lang.String r0 = "digg_count"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            java.util.List r1 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            java.lang.String r0 = "cid"
            boolean r6 = r2.LIZJ(r5, r0, r1, r10)
            goto L34
        La1:
            com.ss.android.ugc.aweme.bullet.data.PreserveDataManager r2 = r8.LIZIZ
            java.lang.String r0 = "digg_status"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.util.List r1 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            java.lang.String r0 = "aweme_id"
            boolean r6 = r2.LIZJ(r6, r0, r1, r10)
            goto L34
        Lb4:
            com.ss.android.ugc.aweme.bullet.data.PreserveDataManager r2 = r8.LIZIZ
            java.lang.String r0 = "follow_status"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.util.List r1 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            java.lang.String r0 = "user_id"
            boolean r6 = r2.LIZJ(r7, r0, r1, r10)
            goto L34
        Lc8:
            boolean r0 = r9.equals(r7)
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData$UpdateDataType r0 = com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData.UpdateDataType.FOLLOW
            goto L21
        Ld2:
            boolean r0 = r9.equals(r6)
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData$UpdateDataType r0 = com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData.UpdateDataType.DIGG
            goto L21
        Ldc:
            com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData$UpdateDataType r0 = com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData.UpdateDataType.NONE
            goto L21
        Le0:
            java.lang.String r2 = "Broadcast: receive twice broadcast, skip"
            java.lang.String r1 = "PreserveData"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r5.printLog(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData.LIZ(java.lang.String, java.util.HashMap):void");
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData$bindView$1$1] */
    public final void bindView(BulletContainerView view, LynxInitDataWrapper lynxInitDataWrapper) {
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(view, "view");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bind: ");
        sb.append(this);
        sb.append(", ");
        sb.append(view);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "PreserveData");
        clearSubscriberWhenBind(view);
        this.LIZ = new WeakReference<>(view);
        if (!this.LIZIZ.getData().isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Bind: reuse ");
            sb2.append(view);
            sb2.append(' ');
            sb2.append(this.LIZIZ.getData());
            bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "PreserveData");
            if (PreserveDataOptimizeSwitch.INSTANCE.getENABLE() && lynxInitDataWrapper != null) {
                lynxInitDataWrapper.put("preserve_data", this.LIZIZ.getData());
            }
            this.LJI.set(true);
        }
        WeakReference<BulletContainerView> weakReference = this.LIZ;
        if (weakReference != null && (bulletContainerView = weakReference.get()) != null) {
            if (this.LIZJ == null) {
                this.LIZJ = new IBulletLifeCycle.Base(this) { // from class: com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData$bindView$1$1
                    public ILynxClientDelegate a;

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final ILynxClientDelegate getLynxClient() {
                        return this.a;
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
                        this.a = iLynxClientDelegate;
                    }

                    {
                        this.a = new ILynxClientDelegate.Base() { // from class: com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData$bindView$1$1$lynxClient$1
                            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                            public final void onDataUpdated(IKitViewService iKitViewService) {
                                ILynxKitViewService iLynxKitViewService;
                                if ((iKitViewService instanceof ILynxKitViewService) && (iLynxKitViewService = (ILynxKitViewService) iKitViewService) != null) {
                                    final BulletContainerWithData bulletContainerWithData = this;
                                    iLynxKitViewService.listenPreserveDataChanged(new Function1<Object, Unit>() { // from class: com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData$bindView$1$1$lynxClient$1$onDataUpdated$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(Object it) {
                                            HashMap map;
                                            HashMap<String, Object> map2;
                                            AtomicBoolean atomicBoolean;
                                            AtomicBoolean atomicBoolean2;
                                            BulletContainerView bulletContainerView2;
                                            AtomicBoolean atomicBoolean3;
                                            BulletContainerView bulletContainerView3;
                                            Integer numLIZIZ;
                                            String string;
                                            Integer numLIZIZ2;
                                            String string2;
                                            BulletContainerView bulletContainerView4;
                                            IKitViewService kitView;
                                            BulletContainerView bulletContainerView5;
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            if (it instanceof HashMap) {
                                                map = (HashMap) it;
                                            } else {
                                                map = null;
                                            }
                                            if (map != null) {
                                                BulletContainerWithData bulletContainerWithData2 = bulletContainerWithData;
                                                Object obj = map.get("preserve_data");
                                                if ((obj instanceof HashMap) && (map2 = (HashMap) obj) != null) {
                                                    bulletContainerWithData2.getClass();
                                                    BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("Callback: ");
                                                    sb3.append(bulletContainerWithData2);
                                                    sb3.append(", ");
                                                    sb3.append(bulletContainerWithData2);
                                                    sb3.append(", data ");
                                                    bulletLogger2.printLog(StringBuilderCache.release(sb3), LogLevel.I, "PreserveData");
                                                    if (bulletContainerWithData2.LJI.compareAndSet(true, false) && !PreserveDataOptimizeSwitch.INSTANCE.getENABLE()) {
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("Callback: hit reuse, skip init data, use preserve data, ");
                                                        sb4.append(bulletContainerWithData2.LIZIZ.getData());
                                                        bulletLogger2.printLog(StringBuilderCache.release(sb4), LogLevel.I, "PreserveData");
                                                        WeakReference<BulletContainerView> weakReference2 = bulletContainerWithData2.LIZ;
                                                        if (weakReference2 != null && (bulletContainerView5 = weakReference2.get()) != null) {
                                                            kitView = bulletContainerView5.getKitView();
                                                        } else {
                                                            kitView = null;
                                                        }
                                                        if ((kitView instanceof ILynxKitViewService) && kitView != null) {
                                                            HashMap map3 = new HashMap();
                                                            map3.put("preserve_data", bulletContainerWithData2.LIZIZ.getData());
                                                            kitView.updateData(map3);
                                                        }
                                                    } else {
                                                        bulletContainerWithData2.LIZIZ(map2);
                                                        if (bulletContainerWithData2.LJII.get()) {
                                                            bulletLogger2.printLog("Callback: receive self, skip", LogLevel.I, "PreserveData");
                                                            bulletContainerWithData2.LJII.compareAndSet(true, false);
                                                            bulletContainerWithData2.LIZIZ.setData(map2);
                                                        } else {
                                                            ArrayList arrayList = new ArrayList();
                                                            Iterator it2 = ((ArrayList) bulletContainerWithData2.LIZIZ.LIZ("user_follow", "user_id", CollectionsKt__CollectionsKt.mutableListOf("follow_status"), map2)).iterator();
                                                            while (it2.hasNext()) {
                                                                HashMap map4 = (HashMap) it2.next();
                                                                BulletLogger bulletLogger3 = BulletLogger.INSTANCE;
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append("Callback: diff user_follow ");
                                                                sb5.append(map4);
                                                                bulletLogger3.printLog(StringBuilderCache.release(sb5), LogLevel.I, "PreserveData");
                                                                Object obj2 = map4.get("follow_status");
                                                                if (obj2 != null) {
                                                                    bulletContainerWithData2.LIZIZ.getClass();
                                                                    Integer numLIZIZ3 = PreserveDataManager.LIZIZ(obj2);
                                                                    if (numLIZIZ3 != null) {
                                                                        Object obj3 = map4.get("user_id");
                                                                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                                                        arrayList.add(new FollowStatus((String) obj3, numLIZIZ3.intValue()));
                                                                    }
                                                                }
                                                                bulletLogger3.printLog("Callback: error status type", LogLevel.E, "PreserveData");
                                                            }
                                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                            Iterator it3 = ((ArrayList) bulletContainerWithData2.LIZIZ.LIZ("aweme_digg", "aweme_id", CollectionsKt__CollectionsKt.mutableListOf("digg_status"), map2)).iterator();
                                                            while (it3.hasNext()) {
                                                                HashMap map5 = (HashMap) it3.next();
                                                                BulletLogger bulletLogger4 = BulletLogger.INSTANCE;
                                                                StringBuilder sb6 = StringBuilderCache.get();
                                                                sb6.append("Callback: diff aweme_digg ");
                                                                sb6.append(map5);
                                                                bulletLogger4.printLog(StringBuilderCache.release(sb6), LogLevel.I, "PreserveData");
                                                                Object obj4 = map5.get("digg_status");
                                                                if (obj4 != null) {
                                                                    bulletContainerWithData2.LIZIZ.getClass();
                                                                    Integer numLIZIZ4 = PreserveDataManager.LIZIZ(obj4);
                                                                    if (numLIZIZ4 != null) {
                                                                        linkedHashMap.put(String.valueOf(map5.get("aweme_id")), numLIZIZ4);
                                                                    }
                                                                }
                                                                bulletLogger4.printLog("Callback: error status type", LogLevel.E, "PreserveData");
                                                            }
                                                            ArrayList arrayList2 = new ArrayList();
                                                            Iterator it4 = ((ArrayList) bulletContainerWithData2.LIZIZ.LIZ("comment_digg", "cid", CollectionsKt__CollectionsKt.mutableListOf("user_digged", "digg_count"), map2)).iterator();
                                                            while (it4.hasNext()) {
                                                                HashMap map6 = (HashMap) it4.next();
                                                                BulletLogger bulletLogger5 = BulletLogger.INSTANCE;
                                                                StringBuilder sb7 = StringBuilderCache.get();
                                                                sb7.append("Callback: diff comment_digg ");
                                                                sb7.append(map6);
                                                                bulletLogger5.printLog(StringBuilderCache.release(sb7), LogLevel.I, "PreserveData");
                                                                Object obj5 = map6.get("user_digged");
                                                                if (obj5 != null) {
                                                                    bulletContainerWithData2.LIZIZ.getClass();
                                                                    numLIZIZ = PreserveDataManager.LIZIZ(obj5);
                                                                } else {
                                                                    numLIZIZ = null;
                                                                }
                                                                Object obj6 = map6.get("cid");
                                                                if (obj6 != null) {
                                                                    string = obj6.toString();
                                                                } else {
                                                                    string = null;
                                                                }
                                                                Object obj7 = map6.get("digg_count");
                                                                if (obj7 != null) {
                                                                    bulletContainerWithData2.LIZIZ.getClass();
                                                                    numLIZIZ2 = PreserveDataManager.LIZIZ(obj7);
                                                                } else {
                                                                    numLIZIZ2 = null;
                                                                }
                                                                Object obj8 = map6.get("aid");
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
                                                                    WeakReference<BulletContainerView> weakReference3 = bulletContainerWithData2.LIZ;
                                                                    if (weakReference3 != null) {
                                                                        bulletContainerView4 = weakReference3.get();
                                                                    } else {
                                                                        bulletContainerView4 = null;
                                                                    }
                                                                    objArr[2] = String.valueOf(bulletContainerView4);
                                                                    arrayList2.add(new C1051100dLl(2, objArr));
                                                                } else {
                                                                    bulletLogger5.printLog("Callback: error status type", LogLevel.E, "PreserveData");
                                                                }
                                                            }
                                                            bulletContainerWithData2.LIZIZ.setData(map2);
                                                            Iterator it5 = arrayList.iterator();
                                                            while (it5.hasNext()) {
                                                                FollowStatus followStatus = (FollowStatus) it5.next();
                                                                C2324161FrX c2324161FrX = bulletContainerWithData2.LIZLLL;
                                                                if (c2324161FrX != null && (atomicBoolean3 = c2324161FrX.LIZIZ) != null && atomicBoolean3.compareAndSet(false, true)) {
                                                                    BulletLogger.INSTANCE.printLog("Callback: EventBus post", LogLevel.I, "PreserveData");
                                                                    WeakReference<BulletContainerView> weakReference4 = bulletContainerWithData2.LIZ;
                                                                    if (weakReference4 != null) {
                                                                        bulletContainerView3 = weakReference4.get();
                                                                    } else {
                                                                        bulletContainerView3 = null;
                                                                    }
                                                                    followStatus.setEnterMethod(String.valueOf(bulletContainerView3));
                                                                    EventBusWrapper.post(followStatus);
                                                                } else {
                                                                    BulletLogger.INSTANCE.printLog("Callback: twice onDataChanged callback, skip", LogLevel.I, "PreserveData");
                                                                }
                                                            }
                                                            for (String str : linkedHashMap.keySet()) {
                                                                C2324101FrR c2324101FrR = bulletContainerWithData2.LJ;
                                                                if (c2324101FrR != null && (atomicBoolean2 = c2324101FrR.LIZIZ) != null && atomicBoolean2.compareAndSet(false, true)) {
                                                                    BulletLogger.INSTANCE.printLog("Callback: EventBus post", LogLevel.I, "PreserveData");
                                                                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                                                                    Object obj9 = linkedHashMap.get(str);
                                                                    Intrinsics.checkNotNull(obj9);
                                                                    iAwemeServiceLJIJI.LIZJ(((Number) obj9).intValue(), str);
                                                                    C21629419e5 c21629419e5 = new C21629419e5(13, str);
                                                                    WeakReference<BulletContainerView> weakReference5 = bulletContainerWithData2.LIZ;
                                                                    if (weakReference5 != null) {
                                                                        bulletContainerView2 = weakReference5.get();
                                                                    } else {
                                                                        bulletContainerView2 = null;
                                                                    }
                                                                    c21629419e5.LJIIL = String.valueOf(bulletContainerView2);
                                                                    EventBusWrapper.post(c21629419e5);
                                                                } else {
                                                                    BulletLogger.INSTANCE.printLog("Callback: twice onDataChanged callback, skip", LogLevel.I, "PreserveData");
                                                                }
                                                            }
                                                            Iterator it6 = arrayList2.iterator();
                                                            while (it6.hasNext()) {
                                                                Object next = it6.next();
                                                                C2324111FrS c2324111FrS = bulletContainerWithData2.LJFF;
                                                                if (c2324111FrS != null && (atomicBoolean = c2324111FrS.LIZIZ) != null && atomicBoolean.compareAndSet(false, true)) {
                                                                    BulletLogger.INSTANCE.printLog("Callback: EventBus post", LogLevel.I, "PreserveData");
                                                                    EventBusWrapper.post(next);
                                                                } else {
                                                                    BulletLogger.INSTANCE.printLog("Callback: twice onDataChanged callback, skip", LogLevel.I, "PreserveData");
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    BulletLogger.INSTANCE.printLog("Receive callback rawData format error, preserve", LogLevel.E, "PreserveData");
                                                }
                                            } else {
                                                BulletLogger.INSTANCE.printLog("Receive callback rawData format error, HashMap", LogLevel.E, "PreserveData");
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, PreserveDataOptimizeSwitch.INSTANCE.getENABLE());
                                }
                            }

                            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                            public final void onLoadSuccess(IKitViewService iKitViewService) {
                                ILynxKitViewService iLynxKitViewService;
                                if ((iKitViewService instanceof ILynxKitViewService) && (iLynxKitViewService = (ILynxKitViewService) iKitViewService) != null) {
                                    iLynxKitViewService.listenPreserveDataChanged(new ALambdaS934S0100000_50(this, 114), PreserveDataOptimizeSwitch.INSTANCE.getENABLE());
                                }
                            }
                        };
                    }
                };
            }
            bulletContainerView.addLifeCycleListener(this.LIZJ);
            bulletContainerView.getProviderFactory().registerWeakHolder(BulletContainerWithData.class, this);
        }
    }
}
