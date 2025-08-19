package com.bytedance.android.livesdk.player.layout;

import X.C0C5I;
import X.C0Q4F;
import X.C0ZP4;
import X.C1134904Pg;
import X.C668970Q5s;
import X.C670070Q9y;
import Y.AConsumerS102S0100000_15;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LIVE_PLAYER_VIEW_LAYOUT_CONFIG;
import com.bytedance.android.livesdk.chatroom.event.InteractPlayViewRefreshEvent;
import com.bytedance.android.livesdk.chatroom.event.PreloadRoomReadyEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import io.reactivex.disposables.CompositeDisposable;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class MultiLinkLivePlayerLayoutManager implements ILivePlayerLayoutManager, Observer<KVData> {
    public ClientUIInfo B;
    public ParseSeiData E;
    public boolean a;
    public long b;
    public boolean c;
    public JSONObject d;
    public LivePlayerLayoutContext f;
    public long i;
    public ILivePlayerPosition j;
    public DataCenter k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6896m;
    public int n;
    public int o;
    public int p;
    public int q;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6897t;
    public boolean u;
    public boolean v;
    public ScheduledFuture<?> x;
    public int e = -1;
    public int g = -1;
    public int h = -1;
    public int r = -1;
    public boolean w = true;
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 223));
    public final CompositeDisposable z = new CompositeDisposable();
    public final List<Integer> A = (List) new SSettingKey<List<? extends Integer>>() { // from class: X.01jA
        {
            CollectionsKt__CollectionsKt.arrayListOf(14, 19);
            CollectionsKt__CollectionsKt.arrayListOf(14, 19);
        }
    }.getValue();
    public boolean C = true;
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 493));

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final String getLayoutName() {
        return "MultiLinkLivePlayerLayoutManager";
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void reset() {
        ALogger.d("MultiLink_TAG", "rest");
        LJ("multi_reset");
        this.j = null;
        this.a = false;
        this.z.clear();
        ScheduledFuture<?> scheduledFuture = this.x;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.x = null;
        }
        if (this.f != null) {
            this.f = null;
        }
        this.l = 0;
        this.f6896m = 0;
        this.d = null;
        this.e = -1;
        this.w = true;
        IInteractService.playModeParams.removeObserver((Observer) this.D.getValue());
        this.u = false;
        DataCenter dataCenter = this.k;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    public static Pair LIZIZ(LivePlayerLayoutContext livePlayerLayoutContext) {
        int screenWidth;
        int screenHeight;
        if (livePlayerLayoutContext.getContainerWidth() != -1) {
            screenWidth = livePlayerLayoutContext.getContainerWidth();
        } else if (livePlayerLayoutContext.getScreenWidth() != -1) {
            screenWidth = livePlayerLayoutContext.getScreenWidth();
        } else {
            screenWidth = ScreenUtils.getScreenWidth();
        }
        if (livePlayerLayoutContext.getContainerHeight() != -1) {
            screenHeight = livePlayerLayoutContext.getContainerHeight();
        } else if (livePlayerLayoutContext.getScreenHeight() != -1) {
            screenHeight = livePlayerLayoutContext.getScreenHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight();
        }
        return new Pair(Integer.valueOf(screenWidth), Integer.valueOf(screenHeight));
    }

    public static JSONObject LIZJ(String str) throws JSONException {
        LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
        if (liveSeiUtil.isJSONType(str) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
            try {
                JSONObject rawSeiJsonObject = liveSeiUtil.getRawSeiJsonObject(str);
                if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                    Object obj = rawSeiJsonObject.get("info");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    return (JSONObject) obj;
                }
                return rawSeiJsonObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.lay.mul18", "gjobbsei", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error message: ");
                sb.append(e);
                ALogger.e("MultiLink_TAG", StringBuilderCache.release(sb));
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        int i;
        int i2;
        JSONObject jSONObject;
        KVData kVData2 = kVData;
        if (kVData2 != null && !TextUtils.isEmpty(kVData2.getKey()) && kVData2.getData() != null) {
            String key = kVData2.getKey();
            if (key.hashCode() == 571471350 && key.equals("status_bar_is_visible")) {
                LivePlayerLayoutContext livePlayerLayoutContext = this.f;
                if (livePlayerLayoutContext != null && (i = this.l) != 0 && (i2 = this.e) != -1 && (jSONObject = this.d) != null) {
                    Intrinsics.checkNotNull(jSONObject);
                    LJI(i, i2, this.f6896m, livePlayerLayoutContext, "StatusBarVisibleChangedEvent", jSONObject);
                } else {
                    this.v = true;
                }
            }
        }
    }

    public final void LJ(String str) {
        if (this.l != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reSetPlayView ;; lastVersion == ");
            sb.append(this.l);
            ALogger.w("MultiLink_TAG", StringBuilderCache.release(sb));
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isPCLandscape(this.l, 0)) {
                ILivePlayerPosition iLivePlayerPosition = this.j;
                if (iLivePlayerPosition != null) {
                    iLivePlayerPosition.setWidth(-1);
                    iLivePlayerPosition.setHeight(-1);
                    iLivePlayerPosition.requestLayout(str);
                }
                DataCenter dataCenter = this.k;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_pc_landscape_close_dynamic_1v6", Boolean.TRUE);
                }
            } else {
                ILivePlayerPosition iLivePlayerPosition2 = this.j;
                if (iLivePlayerPosition2 != null) {
                    iLivePlayerPosition2.setScaleType(2);
                    iLivePlayerPosition2.setWidth(-1);
                    iLivePlayerPosition2.setHeight(-1);
                    iLivePlayerPosition2.setGravity(17);
                    iLivePlayerPosition2.setTop(0);
                    iLivePlayerPosition2.setBottom(0);
                    iLivePlayerPosition2.setLeft(0);
                    iLivePlayerPosition2.setRight(0);
                    iLivePlayerPosition2.requestLayout(str);
                }
            }
            this.l = 0;
            this.f6896m = 0;
            this.f = null;
            this.d = null;
            this.e = -1;
            IInteractService.playModeParams.removeObserver((Observer) this.D.getValue());
        }
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void init(ILivePlayerPosition playPosition) {
        Intrinsics.checkNotNullParameter(playPosition, "playPosition");
        this.a = false;
        this.j = playPosition;
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1134904Pg.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 726), 318), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(261), 318)), this.z);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(InteractPlayViewRefreshEvent.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 727), 318), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(262), 318)), this.z);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C670070Q9y.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 728), 318), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(263), 318)), this.z);
        if (C0Q4F.LIZJ() && C668970Q5s.LJJJJL().enablePreAdjustRenderView()) {
            RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(PreloadRoomReadyEvent.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 729), 318), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(264), 318)), this.z);
        }
        IInteractService.playModeParams.observeForever((Observer) this.D.getValue());
        this.x = TTExecutors.getScheduledThreadPool().schedule((Runnable) this.y.getValue(), 0L, TimeUnit.SECONDS);
    }

    public static boolean LIZLLL(int i, String str) {
        if ((i == 3 || i == 17 || i == 31 || i == 32 || i == 33) && Intrinsics.areEqual(str, "true")) {
            return true;
        }
        return false;
    }

    public final void LJII(Integer num, ClientUIInfo clientUIInfo) {
        int iIntValue;
        if (!C0C5I.LIZ.getValue().booleanValue()) {
            return;
        }
        this.B = clientUIInfo;
        this.C = false;
        if (this.f != null && this.l != 0) {
            if ((num == null || num.intValue() != -1) && this.d != null) {
                LivePlayerLayoutContext livePlayerLayoutContext = this.f;
                int i = this.l;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = this.e;
                }
                JSONObject jSONObject = this.d;
                Intrinsics.checkNotNull(jSONObject);
                LJI(i, iIntValue, this.f6896m, livePlayerLayoutContext, "MultiLinkClientUIInfoChangeEvent", jSONObject);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0121  */
    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldDeal(java.lang.String r22, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.MultiLinkLivePlayerLayoutManager.shouldDeal(java.lang.String, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext):boolean");
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!Intrinsics.areEqual(this.f, layoutContext)) {
            this.f = layoutContext;
        }
        this.k = layoutContext.getDataCenter();
        if (str != null && str.length() != 0) {
            if (!this.a && new SSettingKey<Boolean>() { // from class: X.0Oko
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && layoutContext.getPreviewPlayerPosition() != null && Intrinsics.areEqual(layoutContext.getUseScene(), C0ZP4.LIZIZ)) {
                this.a = true;
                ILivePlayerPosition previewPlayerPosition = layoutContext.getPreviewPlayerPosition();
                if (previewPlayerPosition != null) {
                    ILivePlayerPosition iLivePlayerPosition = this.j;
                    if (iLivePlayerPosition != null) {
                        iLivePlayerPosition.setWidth(previewPlayerPosition.getWidth());
                        iLivePlayerPosition.setHeight(previewPlayerPosition.getHeight());
                        iLivePlayerPosition.setGravity(previewPlayerPosition.getGravity());
                        iLivePlayerPosition.setLeft(previewPlayerPosition.getLeft());
                        iLivePlayerPosition.setTop(previewPlayerPosition.getTop());
                        iLivePlayerPosition.setRight(previewPlayerPosition.getRight());
                        iLivePlayerPosition.setBottom(previewPlayerPosition.getBottom());
                        iLivePlayerPosition.setTranslationX(previewPlayerPosition.getTranslationX());
                        iLivePlayerPosition.setTranslationY(previewPlayerPosition.getTranslationY());
                        iLivePlayerPosition.setScaleX(previewPlayerPosition.getScaleX());
                        iLivePlayerPosition.setScaleY(previewPlayerPosition.getScaleY());
                        iLivePlayerPosition.setScaleType(previewPlayerPosition.getScaleType());
                        iLivePlayerPosition.setDisplayRatio(previewPlayerPosition.getDisplayRatio());
                        iLivePlayerPosition.requestLayout(from);
                    }
                    ALogger.i("MultiLink_TAG", "resizeRenderViewByPreviewPlayerPositionIfNeed");
                }
            }
            JSONObject jSONObjectLIZJ = LIZJ(str);
            if (jSONObjectLIZJ != null) {
                try {
                    if (jSONObjectLIZJ.has("app_data")) {
                        String string = JSONObjectProtectorUtils.getString(jSONObjectLIZJ, "app_data");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        JSONObject jSONObject = new JSONObject(new Regex("\\\\").replace(string, ""));
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("canvas");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        int iOptInt = jSONObject.optInt(MicroConstants.Key.VERSION);
                        int iOptInt2 = jSONObject.optInt("ui_layout");
                        int iOptInt3 = jSONObject.optInt("style");
                        if (this.B == null && jSONObject.has("ui_feature_list") && this.C && C0C5I.LIZ.getValue().booleanValue()) {
                            this.C = false;
                            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "ui_feature_list");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("ui_feature_list", jSONArray);
                            this.B = (ClientUIInfo) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), new TypeToken<ClientUIInfo>() { // from class: X.0QBa
                            }.getType());
                        }
                        this.f6896m = iOptInt3;
                        if (!LIVE_PLAYER_VIEW_LAYOUT_CONFIG.INSTANCE.getValue().containsKey(Integer.valueOf(iOptInt)) && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isSupportedCommonUILayoutBySei(iOptInt, iOptInt2)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        String strOptString = jSONObject.optString("show_player");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        boolean zLIZLLL = LIZLLL(iOptInt, strOptString);
                        if ((iOptInt >= 8 || zLIZLLL) && z) {
                            if (System.currentTimeMillis() - this.s > 15000) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (this.l == iOptInt && !z2 && !this.w) {
                                if (layoutContext.isFoldScreen() && FoldScreenUtils.LIZ() != this.r) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (layoutContext.getScreenWidth() != this.h) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (layoutContext.getScreenHeight() == this.g) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                if (z3 || this.f6897t || this.v || z4 || z5) {
                                    LJI(iOptInt, iOptInt2, this.f6896m, layoutContext, from, jSONObjectOptJSONObject);
                                }
                            } else {
                                this.l = iOptInt;
                                this.e = iOptInt2;
                                this.d = jSONObjectOptJSONObject;
                                this.s = System.currentTimeMillis();
                                LJI(iOptInt, iOptInt2, iOptInt3, layoutContext, from, jSONObjectOptJSONObject);
                                if (this.w) {
                                    this.w = false;
                                }
                            }
                        } else {
                            LJ(from);
                        }
                    } else {
                        LJ(from);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.lay.mul18", "res9renvbsei", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error message: ");
                    sb.append(e);
                    ALogger.e("MultiLink_TAG", StringBuilderCache.release(sb));
                }
            }
            if (new SSettingKey<Boolean>() { // from class: X.0Ol5
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && !this.u) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("registerStatusBarVisibleChanged, dataCenter=");
                sb2.append(this.k);
                sb2.append(", statusBarVisible=");
                DataCenter dataCenter = this.k;
                if (dataCenter != null) {
                    obj = dataCenter.get("status_bar_is_visible", (String) Boolean.TRUE);
                } else {
                    obj = null;
                }
                sb2.append(obj);
                ALogger.i("MultiLink_TAG", StringBuilderCache.release(sb2));
                this.u = true;
                DataCenter dataCenter2 = this.k;
                if (dataCenter2 != null) {
                    dataCenter2.observe("status_bar_is_visible", this);
                }
            }
        }
    }

    public final void LJI(int i, int i2, int i3, LivePlayerLayoutContext livePlayerLayoutContext, String str, JSONObject jSONObject) {
        if (livePlayerLayoutContext == null) {
            return;
        }
        this.h = livePlayerLayoutContext.getScreenWidth();
        this.g = livePlayerLayoutContext.getScreenHeight();
        this.r = FoldScreenUtils.LIZ();
        LJFF(i, i2, i3, livePlayerLayoutContext, str, jSONObject);
        if (this.v) {
            this.v = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final int r23, final int r24, int r25, final com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r26, final java.lang.String r27, final org.json.JSONObject r28) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.MultiLinkLivePlayerLayoutManager.LJFF(int, int, int, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext, java.lang.String, org.json.JSONObject):void");
    }
}
