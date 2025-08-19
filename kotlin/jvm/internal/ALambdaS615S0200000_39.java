package kotlin.jvm.internal;

import X.AnonymousClass1255;
import X.C0PEI;
import X.C122J;
import X.C124M;
import X.C124W;
import X.C12BM;
import X.C12P2;
import X.C19545211Sd;
import X.C19552811Vb;
import X.C19656111oa;
import X.C19705111wU;
import X.C19710011xH;
import X.C197348123b;
import X.C197386124n;
import X.C19758012Bz;
import X.C1EWE;
import X.C2537209qB;
import X.C646030PFm;
import X.C826900WPd;
import X.InterfaceC1162204Zt;
import X.InterfaceC19546411Sp;
import X.InterfaceC19710611xN;
import X.InterfaceC19711611xX;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.business.download.DownloadOuterService;
import com.bytedance.android.gamecp.business.downloadview.DownloadUIView;
import com.bytedance.android.gamecp.business.downloadview.GameDownloadEngine;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5;
import com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListComponent;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.timer.GameCardShowTimer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.LoginFailErrorType;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGEnjoyPlayProvider;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.dsp.luna.ProgressLayout;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public class ALambdaS615S0200000_39 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(InterfaceC19711611xX interfaceC19711611xX, C19710011xH c19710011xH, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC19711611xX;
        this.l1 = c19710011xH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(Context context, C19545211Sd c19545211Sd, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
        this.l1 = c19545211Sd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS615S0200000_39(GameDownloadEngine gameDownloadEngine, GameDownloadEngine gameDownloadEngine2, Function2<? super Boolean, ? super Pair<Integer, String>, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = gameDownloadEngine;
        this.l0 = gameDownloadEngine2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(GamePromoteCardWidget gamePromoteCardWidget, Boolean bool, int i) {
        super(2);
        this.$t = i;
        this.l1 = gamePromoteCardWidget;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(DoubleBallLoadingDialog doubleBallLoadingDialog, CGEnjoyPlayProvider cGEnjoyPlayProvider, int i) {
        super(2);
        this.$t = i;
        this.l0 = doubleBallLoadingDialog;
        this.l1 = cGEnjoyPlayProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(ILunaDownloadButton iLunaDownloadButton, ProgressLayout progressLayout, int i) {
        super(2);
        this.$t = i;
        this.l0 = iLunaDownloadButton;
        this.l1 = progressLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS615S0200000_39(ILunaDownloadButton iLunaDownloadButton, ILunaDownloadButton iLunaDownloadButton2, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l0 = iLunaDownloadButton;
        this.l1 = iLunaDownloadButton2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(TrackRegisterStrategy trackRegisterStrategy, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = trackRegisterStrategy;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(GamePromoteCardWidgetV2 gamePromoteCardWidgetV2, RoomContext roomContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = gamePromoteCardWidgetV2;
        this.l0 = roomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(GamePromoteCardWidget gamePromoteCardWidget, RoomContext roomContext, int i) {
        super(2);
        this.$t = i;
        this.l1 = gamePromoteCardWidget;
        this.l0 = roomContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        GameCardShowTimer gameCardShowTimer = (GameCardShowTimer) aLambdaS615S0200000_39.l1;
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) aLambdaS615S0200000_39.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code=");
        sb.append(iIntValue);
        sb.append(" ,msg=");
        sb.append((String) obj2);
        GameCardShowTimer.LIZJ(gameCardShowTimer, "explain_card_timer_show_failed", gameIntroduceCardItem, null, StringBuilderCache.release(sb), 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            C0PEI c0peiLIZ = C646030PFm.LIZ(IDownloadOuterService.class);
            if ((c0peiLIZ instanceof DownloadOuterService) && c0peiLIZ != null) {
                DownloadOuterService.LIZIZ((Context) aLambdaS615S0200000_39.l0, (C19545211Sd) aLambdaS615S0200000_39.l1, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        LoginFailErrorType failType = (LoginFailErrorType) obj;
        Intrinsics.checkNotNullParameter(failType, "failType");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        LoginFailErrorType.Companion.getClass();
        int i = C12BM.LIZ[failType.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            ((Function0) aLambdaS615S0200000_39.l1).invoke();
        } else {
            ((Function0) aLambdaS615S0200000_39.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取进房接口数据失败->code=");
        sb.append(iIntValue);
        sb.append(",error=");
        sb.append((String) obj2);
        C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb));
        ((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).LJII((Boolean) aLambdaS615S0200000_39.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(AudienceGameDetailInfoWidgetV5 audienceGameDetailInfoWidgetV5, TextView textView, int i) {
        super(2);
        this.$t = i;
        this.l1 = audienceGameDetailInfoWidgetV5;
        this.l0 = textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Pair pair = (Pair) obj2;
        GameDownloadEngine gameDownloadEngine = (GameDownloadEngine) aLambdaS615S0200000_39.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performDownloadAction downloadHelper.clickDownload end success=");
        sb.append(zBooleanValue);
        sb.append("---info=");
        sb.append(pair);
        gameDownloadEngine.LJ(StringBuilderCache.release(sb));
        ((Function2) aLambdaS615S0200000_39.l0).invoke(Boolean.valueOf(zBooleanValue), pair);
        if (zBooleanValue) {
            GameDownloadEngine gameDownloadEngine2 = (GameDownloadEngine) aLambdaS615S0200000_39.l1;
            gameDownloadEngine2.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("realClick isClick=");
            sb2.append(true);
            gameDownloadEngine2.LJ(StringBuilderCache.release(sb2));
            Object value = gameDownloadEngine2.j.getValue();
            Context context = gameDownloadEngine2.a;
            C19545211Sd c19545211Sd = gameDownloadEngine2.g;
            Intrinsics.checkNotNull(c19545211Sd);
            value.getClass();
            DownloadOuterService.LIZIZ(context, c19545211Sd, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        RoomContext roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        ((Number) obj).intValue();
        if (!((GamePromoteCardWidgetV2) aLambdaS615S0200000_39.l1).b.isCleared() && !((GamePromoteCardWidgetV2) aLambdaS615S0200000_39.l1).b.V && ((roomContext = (RoomContext) aLambdaS615S0200000_39.l0) == null || !roomContext.isCleared())) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1 = ((GamePromoteCardWidgetV2) aLambdaS615S0200000_39.l1).b.el1();
            Boolean bool = Boolean.FALSE;
            interfaceC1162204ZtEl1.setValue(bool);
            RoomContext roomContext2 = (RoomContext) aLambdaS615S0200000_39.l0;
            if (roomContext2 != null && (interfaceC1162204ZtHl1 = roomContext2.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(bool);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        LunaApkInfo lunaApkInfo = (LunaApkInfo) obj;
        LunaApkInfo lunaApkInfo2 = (LunaApkInfo) obj2;
        if (lunaApkInfo != null && lunaApkInfo.a != null && lunaApkInfo.b != null) {
            LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
            if (Intrinsics.areEqual(lunaApkInfo, LunaDownloadUtils.LJIIIZ)) {
                ((ILunaDownloadButton) aLambdaS615S0200000_39.l0).LJ(ILunaDownloadButton.DownloadState.RESUME_AND_NEW_DIALOG, null);
            } else {
                LunaDownloadUtils.LJIILLIIL();
                LunaDownloadUtils.LJIJ(lunaApkInfo);
                ((ILunaDownloadButton) aLambdaS615S0200000_39.l0).LJ(ILunaDownloadButton.DownloadState.READY, null);
            }
            ((Function1) aLambdaS615S0200000_39.l1).invoke(Boolean.TRUE);
        } else {
            ((ILunaDownloadButton) aLambdaS615S0200000_39.l0).LJ(ILunaDownloadButton.DownloadState.DISABLE_DEFAULT, null);
            ((Function1) aLambdaS615S0200000_39.l1).invoke(Boolean.FALSE);
        }
        ((ILunaDownloadButton) aLambdaS615S0200000_39.l0).setResponseRealLunaApkInfo(lunaApkInfo2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        ((Number) obj).floatValue();
        float fFloatValue = ((Number) obj2).floatValue();
        ILunaDownloadButton.DownloadState buttonState = ((ILunaDownloadButton) aLambdaS615S0200000_39.l0).getButtonState();
        ILunaDownloadButton.DownloadState downloadState = ILunaDownloadButton.DownloadState.IN_PROGRESS;
        if (buttonState == downloadState) {
            ILunaDownloadButton iLunaDownloadButton = (ILunaDownloadButton) aLambdaS615S0200000_39.l0;
            String str = C12P2.LIZ;
            iLunaDownloadButton.LJ(downloadState, C12P2.LJ(Float.valueOf(fFloatValue), 2));
        } else if (((ProgressLayout) aLambdaS615S0200000_39.l1).k && ((ILunaDownloadButton) aLambdaS615S0200000_39.l0).getButtonState() == ILunaDownloadButton.DownloadState.READY) {
            ILunaDownloadButton iLunaDownloadButton2 = (ILunaDownloadButton) aLambdaS615S0200000_39.l0;
            String str2 = C12P2.LIZ;
            iLunaDownloadButton2.LJ(downloadState, C12P2.LJ(Float.valueOf(fFloatValue), 2));
            ((ProgressLayout) aLambdaS615S0200000_39.l1).k = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        Rect rect = (Rect) obj2;
        if (((AudienceGameDetailInfoWidgetV5) aLambdaS615S0200000_39.l1).context != null && bitmap != null) {
            byte[] ninePatchChunk = bitmap.getNinePatchChunk();
            if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                if (rect != null) {
                    rect.right += C826900WPd.LIZIZ(8.0f);
                }
                ((TextView) aLambdaS615S0200000_39.l0).setBackground(new NinePatchDrawable(((AudienceGameDetailInfoWidgetV5) aLambdaS615S0200000_39.l1).context.getResources(), bitmap, ninePatchChunk, rect, null));
            } else {
                ((TextView) aLambdaS615S0200000_39.l0).setBackground(new BitmapDrawable(((AudienceGameDetailInfoWidgetV5) aLambdaS615S0200000_39.l1).context.getResources(), bitmap));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        Rect rect = (Rect) obj2;
        if (((AudienceGameDetailInfoWidgetV5) aLambdaS615S0200000_39.l1).context != null && bitmap != null) {
            byte[] ninePatchChunk = bitmap.getNinePatchChunk();
            if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                ((TextView) aLambdaS615S0200000_39.l0).setBackground(new NinePatchDrawable(((AudienceGameDetailInfoWidgetV5) aLambdaS615S0200000_39.l1).context.getResources(), bitmap, ninePatchChunk, rect, null));
            } else {
                ((TextView) aLambdaS615S0200000_39.l0).setBackground(new BitmapDrawable(((AudienceGameDetailInfoWidgetV5) aLambdaS615S0200000_39.l1).context.getResources(), bitmap));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        RoomContext roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        ((Number) obj).intValue();
        if (!((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).b.isCleared() && !((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).b.V && ((roomContext = (RoomContext) aLambdaS615S0200000_39.l0) == null || !roomContext.isCleared())) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1 = ((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).b.el1();
            Boolean bool = Boolean.FALSE;
            interfaceC1162204ZtEl1.setValue(bool);
            RoomContext roomContext2 = (RoomContext) aLambdaS615S0200000_39.l0;
            if (roomContext2 != null && (interfaceC1162204ZtHl1 = roomContext2.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(bool);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS615S0200000_39(ColListComponent colListComponent, ColListComponent colListComponent2, RecyclerViewItemWidget<C19656111oa> recyclerViewItemWidget) {
        super(2);
        this.$t = recyclerViewItemWidget;
        this.l1 = colListComponent;
        this.l0 = colListComponent2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        Object first;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Pair pair = (Pair) obj2;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("downloadStatus", Integer.valueOf(((DownloadUIView) aLambdaS615S0200000_39.l1).c));
        javaOnlyMap.put("process", Float.valueOf(((DownloadUIView) aLambdaS615S0200000_39.l1).d));
        javaOnlyMap.put("errorCode", Integer.valueOf(((DownloadUIView) aLambdaS615S0200000_39.l1).e));
        javaOnlyMap.put("downloadRedeemText", ((DownloadUIView) aLambdaS615S0200000_39.l1).f);
        javaOnlyMap.put("isInstallPackage", Boolean.valueOf(((DownloadUIView) aLambdaS615S0200000_39.l1).h));
        javaOnlyMap.put("packageName", ((DownloadUIView) aLambdaS615S0200000_39.l1).i);
        if (zBooleanValue) {
            InterfaceC19546411Sp interfaceC19546411Sp = (InterfaceC19546411Sp) aLambdaS615S0200000_39.l0;
            if (interfaceC19546411Sp != null) {
                interfaceC19546411Sp.LIZ(0, javaOnlyMap);
            }
        } else {
            Object second = null;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            javaOnlyMap.put("forbidCode", first);
            if (pair != null) {
                second = pair.getSecond();
            }
            javaOnlyMap.put("forbidMsg", second);
            InterfaceC19546411Sp interfaceC19546411Sp2 = (InterfaceC19546411Sp) aLambdaS615S0200000_39.l0;
            if (interfaceC19546411Sp2 != null) {
                interfaceC19546411Sp2.LIZ(1, javaOnlyMap);
            }
        }
        DownloadUIView downloadUIView = (DownloadUIView) aLambdaS615S0200000_39.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx performDownloadAction callBack isSuccess = ");
        sb.append(zBooleanValue);
        sb.append(" ---info = ");
        sb.append(pair);
        sb.append(" ---params=");
        sb.append(javaOnlyMap);
        downloadUIView.LJIIIIZZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        Object obj3;
        String string;
        C124M c124mLIZIZ;
        Long l;
        String string2;
        Long l2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2537209qB c2537209qB = (C2537209qB) obj2;
        if (((DoubleBallLoadingDialog) aLambdaS615S0200000_39.l0).isShowing()) {
            C122J.LIZIZ((DoubleBallLoadingDialog) aLambdaS615S0200000_39.l0);
        }
        Pair[] pairArr = new Pair[4];
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("query_result", obj3);
        if (c2537209qB == null || !Intrinsics.areEqual(c2537209qB.a, Boolean.TRUE)) {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("enjoy_card_has_bought", str);
        String str2 = "";
        if (c2537209qB == null || (l2 = c2537209qB.b) == null || (string = l2.toString()) == null) {
            string = "";
        }
        pairArr[2] = TuplesKt.to("enjoy_card_available_days", string);
        if (c2537209qB != null && (l = c2537209qB.c) != null && (string2 = l.toString()) != null) {
            str2 = string2;
        }
        pairArr[3] = TuplesKt.to("enjoy_card_expire_time", str2);
        Map<String, String> params = MapsKt__MapsKt.mapOf(pairArr);
        C124W c124wLIZ = AnonymousClass1255.LIZ((CGEnjoyPlayProvider) aLambdaS615S0200000_39.l1);
        if (c124wLIZ != null) {
            Intrinsics.checkNotNullParameter(params, "params");
            C197386124n c197386124n = c124wLIZ.f3999m;
            c197386124n.getClass();
            c197386124n.LIZ.LJL("dygame_tech_cg_enjoy_card_fallback_query_result", params);
        }
        C19758012Bz c19758012Bz = ((CGEnjoyPlayProvider) aLambdaS615S0200000_39.l1).a;
        if (c19758012Bz != null && (c124mLIZIZ = C197348123b.LIZIZ(c19758012Bz)) != null) {
            c124mLIZIZ.LJJJJL(params);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS615S0200000_39 r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            X.0vll r12 = (X.C1759140vll) r12
            X.11oa r13 = (X.C19656111oa) r13
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            org.json.JSONObject r1 = r12.LIZIZ
            r7 = 0
            if (r1 == 0) goto La7
            java.lang.Object r0 = r11.l1
            com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListComponent r0 = (com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListComponent) r0
            java.lang.Object r2 = r11.l0
            com.bytedance.ies.sve_list.RecyclerViewItemWidget r2 = (com.bytedance.ies.sve_list.RecyclerViewItemWidget) r2
            r5 = 0
            X.11oa r6 = r0.LIZLLL(r5, r5, r1)
            if (r13 == 0) goto L82
            X.11p3<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps> r0 = r13.LJ
            if (r0 == 0) goto L40
            java.util.List<P extends X.11rK> r0 = r0.LIZ
            if (r0 == 0) goto L40
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L2e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r1 = r3.next()
            boolean r0 = r1 instanceof X.C19636411lP
            if (r0 != 0) goto L2e
            r4.add(r1)
            goto L2e
        L40:
            r0 = r7
            if (r13 == 0) goto L82
            goto L54
        L44:
            X.11p3<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps> r0 = r6.LJ
            if (r0 == 0) goto L40
            java.util.List<P extends X.11rK> r1 = r0.LIZ
            if (r1 == 0) goto L40
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r4)
            java.util.List r0 = kotlin.collections.CollectionsKt.plus(r0, r1)
        L54:
            java.lang.String r8 = r13.LIZ
            java.lang.String r9 = r13.LIZIZ
            X.11oZ r10 = r6.LIZJ
            if (r0 == 0) goto L60
            int r5 = r0.size()
        L60:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r5)
            if (r0 == 0) goto L6b
            X.11p3 r7 = new X.11p3
            r7.<init>(r0)
        L6b:
            r12 = r7
            X.11ob r13 = r13.LJFF
            java.lang.String r0 = "ID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "_id"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "selfProps"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.11oa r7 = new X.11oa
            r7.<init>(r8, r9, r10, r11, r12, r13)
        L82:
            com.bytedance.ies.sve_core.Store r3 = r2.obtainStore()     // Catch: java.lang.Exception -> L9b
            X.11rX r2 = new X.11rX     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = "audience_game_detail_center_props_state"
            r2.<init>(r0)     // Catch: java.lang.Exception -> L9b
            X.11oh r1 = new X.11oh     // Catch: java.lang.Exception -> L9b
            X.11od r0 = new X.11od     // Catch: java.lang.Exception -> L9b
            r0.<init>(r7)     // Catch: java.lang.Exception -> L9b
            r1.<init>(r0)     // Catch: java.lang.Exception -> L9b
            r3.Yk1(r2, r1)     // Catch: java.lang.Exception -> L9b
            return r7
        L9b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.bu.gam2.com3.lay2.col8.ColListComponent$createWidget$2$1"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        La7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS615S0200000_39.invoke$4(kotlin.jvm.internal.ALambdaS615S0200000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS615S0200000_39 r8, java.lang.Object r9, java.lang.Object r10) {
        /*
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r0 = r9.booleanValue()
            java.lang.Number r10 = (java.lang.Number) r10
            float r3 = r10.floatValue()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r8.l1
            com.bytedance.android.gamecp.common.track.TrackRegisterStrategy r0 = (com.bytedance.android.gamecp.common.track.TrackRegisterStrategy) r0
            int r0 = r0.getAutoReportStrategy()
            r0 = r0 & 1
            if (r0 <= 0) goto L96
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.Object r0 = r8.l1
            com.bytedance.android.gamecp.common.track.TrackRegisterStrategy r0 = (com.bytedance.android.gamecp.common.track.TrackRegisterStrategy) r0
            java.util.Map r1 = r0.getShowExtraAttrs()
            com.bytedance.android.gamecp.common.track.GamecpTracker r3 = com.bytedance.android.gamecp.common.track.GamecpTracker.LIZ
            java.lang.Object r0 = r8.l0
            android.view.View r0 = (android.view.View) r0
            com.bytedance.android.gamecp.common.track.GamecpTracker.LJJIIZI(r0, r1)
            r4.putAll(r1)
            java.lang.Object r0 = r8.l1
            com.bytedance.android.gamecp.common.track.TrackRegisterStrategy r0 = (com.bytedance.android.gamecp.common.track.TrackRegisterStrategy) r0
            X.11H5 r7 = r0.getGPTrackShowConfig()
            if (r7 == 0) goto L8f
            java.lang.Object r6 = r8.l0
            android.view.View r6 = (android.view.View) r6
            r5 = 0
            if (r6 == 0) goto L8f
            boolean r0 = r7.LIZ
            if (r0 == 0) goto L8f
            com.bytedance.android.gamecp.common.track.TrackViewUtils r0 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZ
            r0.getClass()
            android.view.View r1 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZLLL(r6)
            if (r1 == 0) goto L9e
            r0 = 2131379036(0x7f0a435c, float:1.8378321E38)
            java.lang.Object r2 = r1.getTag(r0)
        L5a:
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableSet(r2)
            if (r0 == 0) goto L9c
            java.util.Set r2 = (java.util.Set) r2
            if (r2 != 0) goto L6b
        L64:
            java.lang.String r1 = "GPTrackShowConfigManager"
            java.lang.String r0 = "cannot get Show Set from rootView, cannot report first Show attribute"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LJ(r1, r0)
        L6b:
            java.lang.String r0 = r7.LIZIZ
            if (r0 != 0) goto L73
            java.lang.String r0 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZ(r6)
        L73:
            if (r2 == 0) goto L8f
            boolean r0 = r2.add(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L8f
            r0.booleanValue()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L99
            java.lang.String r1 = "1"
        L8a:
            java.lang.String r0 = "is_first_show"
            r4.put(r0, r1)
        L8f:
            java.lang.Object r0 = r8.l0
            android.view.View r0 = (android.view.View) r0
            r3.LJJIIZ(r0, r4)
        L96:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L99:
            java.lang.String r1 = "0"
            goto L8a
        L9c:
            r2 = r5
            goto L64
        L9e:
            r2 = r5
            goto L5a
        La0:
            java.lang.Object r0 = r8.l1
            com.bytedance.android.gamecp.common.track.TrackRegisterStrategy r0 = (com.bytedance.android.gamecp.common.track.TrackRegisterStrategy) r0
            int r0 = r0.getAutoReportStrategy()
            r0 = r0 & 2
            if (r0 <= 0) goto L96
            com.bytedance.android.gamecp.common.track.GamecpTracker r2 = com.bytedance.android.gamecp.common.track.GamecpTracker.LIZ
            java.lang.Object r1 = r8.l0
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r0 = r8.l1
            com.bytedance.android.gamecp.common.track.TrackRegisterStrategy r0 = (com.bytedance.android.gamecp.common.track.TrackRegisterStrategy) r0
            java.util.Map r0 = r0.getDurationTempExtraAttrs()
            r2.LJJIIJZLJL(r1, r3, r0)
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS615S0200000_39.invoke$5(kotlin.jvm.internal.ALambdaS615S0200000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        IFeedPlayerController iFeedPlayerController;
        Long lValueOf;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).floatValue();
        if (zBooleanValue) {
            InterfaceC19711611xX interfaceC19711611xX = (InterfaceC19711611xX) aLambdaS615S0200000_39.l0;
            Long lValueOf2 = null;
            if (interfaceC19711611xX != null) {
                lValueOf = Long.valueOf(interfaceC19711611xX.getRoomId());
            } else {
                lValueOf = null;
            }
            InterfaceC19711611xX interfaceC19711611xX2 = (InterfaceC19711611xX) aLambdaS615S0200000_39.l0;
            if (interfaceC19711611xX2 != null) {
                lValueOf2 = Long.valueOf(interfaceC19711611xX2.getOwnerUserId());
            }
            String str = ((C19710011xH) aLambdaS615S0200000_39.l1).b;
            String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
            currentUserId.toString();
            C19552811Vb.LJI("livesdk_live_show", new String[0], MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", "promote_detail"), TuplesKt.to("enter_method", str), TuplesKt.to("action_type", "click"), TuplesKt.to("user_id", currentUserId), TuplesKt.to("room_id", String.valueOf(lValueOf)), TuplesKt.to("anchor_id", String.valueOf(lValueOf2)), TuplesKt.to("promote_game_id", String.valueOf(C19705111wU.LIZLLL)), TuplesKt.to("promote_game_name", String.valueOf(C19705111wU.LJ))));
        }
        C19710011xH c19710011xH = (C19710011xH) aLambdaS615S0200000_39.l1;
        InterfaceC19710611xN interfaceC19710611xN = c19710011xH.f;
        if (interfaceC19710611xN != null && (iFeedPlayerController = c19710011xH.j) != null) {
            iFeedPlayerController.LJI(zBooleanValue, interfaceC19710611xN);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS615S0200000_39 aLambdaS615S0200000_39, Object obj, Object obj2) {
        boolean zBooleanValue;
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) obj;
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (gameIntroduceCardItem != null && zBooleanValue2) {
            C1EWE.LIZIZ(4, "game-promote-backend", "gameCp getBackendData success.");
            FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "net_begin");
            ((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).b.G = SystemClock.elapsedRealtime();
            if (!((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).b.isCleared() && !((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).LJIL(gameIntroduceCardItem.getRoomID())) {
                ((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).LJIJJLI(gameIntroduceCardItem);
                ((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).b.bl1().setValue(Boolean.TRUE);
                gameIntroduceCardItem.k = ((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).b.bl1().getValue().booleanValue();
                Boolean bool = (Boolean) aLambdaS615S0200000_39.l0;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                gameIntroduceCardItem.h = zBooleanValue;
                ((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).LJIJJ("tech start", gameIntroduceCardItem, null);
                CardAnimationControllerPreView.LJIJJ(((GamePromoteCardWidget) aLambdaS615S0200000_39.l1).q, gameIntroduceCardItem, "card_update_from_enter_backend", null, null, 28);
            }
        } else {
            C1EWE.LIZIZ(6, "game-promote-backend", "未讲解");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(DownloadUIView downloadUIView, InterfaceC19546411Sp interfaceC19546411Sp, int i) {
        super(2);
        this.$t = i;
        this.l1 = downloadUIView;
        this.l0 = interfaceC19546411Sp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS615S0200000_39(GameCardShowTimer gameCardShowTimer, GameIntroduceCardItem gameIntroduceCardItem, int i) {
        super(2);
        this.$t = i;
        this.l1 = gameCardShowTimer;
        this.l0 = gameIntroduceCardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS615S0200000_39(Function0 function0, Function0<Unit> function02, Function0<Unit> function03) {
        super(2);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
    }
}
