package kotlin.jvm.internal;

import X.C09E0;
import X.C1061103yg;
import X.C1119640f8J;
import X.C1135790fYM;
import X.C1137150faY;
import X.C1137170faa;
import X.C1146940fqL;
import X.C1389830mA6;
import X.C1787100wUr;
import X.C1787160wUx;
import X.C464620I3t;
import X.InterfaceC1110020esn;
import X.InterfaceC1119330f7o;
import X.InterfaceC1130430fPi;
import X.InterfaceC1134780fWj;
import X.InterfaceC1136760fZv;
import X.InterfaceC1389850mA8;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.cutsame.cut_android.NLEPrepareListener;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDialogPanel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.circle.CircleResultFragment;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardComponent;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageAnchorManager;
import com.ss.android.ugc.aweme.hotspot.hotsearch.widget.HotspotWidgetAction;
import com.ss.android.ugc.aweme.lite.dylite_assistant.view.AssistantWithCommendViewV1;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shortcut.SearchAiDesktopWidgetUtil;
import com.ss.android.ugc.aweme.servicimpl.common.CreativeVideoQualityServiceImpl;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.CutSourceType;
import com.ss.android.ugc.luckybird.pendant.core.view.material.element.FormatTextView;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import defpackage.v2;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS962S0100000_25 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(C1389830mA6 c1389830mA6, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1389830mA6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(DesktopRequestData desktopRequestData, int i) {
        super(2);
        this.$t = i;
        this.l0 = desktopRequestData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(BargainStartupDialogTask bargainStartupDialogTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = bargainStartupDialogTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS962S0100000_25(CompletionBlock completionBlock, CompletionBlock<InterfaceC1119330f7o> completionBlock2) {
        super(2);
        this.$t = completionBlock2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(RedPacketDialogPanel redPacketDialogPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = redPacketDialogPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(CircleResultFragment circleResultFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = circleResultFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(FeedTaskGuideCardComponent feedTaskGuideCardComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedTaskGuideCardComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(AssistantWithCommendViewV1 assistantWithCommendViewV1, int i) {
        super(2);
        this.$t = i;
        this.l0 = assistantWithCommendViewV1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(CreativeVideoQualityServiceImpl creativeVideoQualityServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = creativeVideoQualityServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(IUploadCallback iUploadCallback, int i) {
        super(2);
        this.$t = i;
        this.l0 = iUploadCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS962S0100000_25(BaseCompatTaskHandler baseCompatTaskHandler, BaseCompatTaskHandler<T> baseCompatTaskHandler2) {
        super(2);
        this.$t = baseCompatTaskHandler2;
        this.l0 = baseCompatTaskHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS962S0100000_25(AbsBlockComponent absBlockComponent, AbsBlockComponent<T> absBlockComponent2) {
        super(2);
        this.$t = absBlockComponent2;
        this.l0 = absBlockComponent;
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
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS962S0100000_25(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS962S0100000_25(IpcBaseCallback ipcBaseCallback, IpcBaseCallback<String> ipcBaseCallback2) {
        super(2);
        this.$t = ipcBaseCallback2;
        this.l0 = ipcBaseCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(BdpHostSupportService.PluginCallback pluginCallback, int i) {
        super(2);
        this.$t = i;
        this.l0 = pluginCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(InterfaceC1130430fPi interfaceC1130430fPi, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1130430fPi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(InterfaceC1110020esn interfaceC1110020esn, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1110020esn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(C1146940fqL c1146940fqL, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1146940fqL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(FormatTextView formatTextView, int i) {
        super(2);
        this.$t = i;
        this.l0 = formatTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS962S0100000_25(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            SearchAiDesktopWidgetUtil.LIZ = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
            DesktopRequestData desktopRequestData = (DesktopRequestData) aLambdaS962S0100000_25.l0;
            desktopAppManager.getClass();
            DesktopAppManager.LJIIZILJ(true, desktopRequestData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        ((IpcBaseCallback) aLambdaS962S0100000_25.l0).onResponse(103, errMsg, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
            DesktopRequestData desktopRequestData = (DesktopRequestData) aLambdaS962S0100000_25.l0;
            desktopAppManager.getClass();
            DesktopAppManager.LJIIZILJ(true, desktopRequestData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        String filePath = (String) obj;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        ((CreativeVideoQualityServiceImpl) aLambdaS962S0100000_25.l0).LJIIJJI((Float) obj2, filePath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InterfaceC1130430fPi interfaceC1130430fPi = (InterfaceC1130430fPi) aLambdaS962S0100000_25.l0;
        if (interfaceC1130430fPi != null) {
            interfaceC1130430fPi.invoke(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        ((IUploadCallback) aLambdaS962S0100000_25.l0).LIZ(num, null, null, false);
        ((IUploadCallback) aLambdaS962S0100000_25.l0).uploadTaskResult2(false, null, null, num, (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        ViewGroup pendant = (ViewGroup) obj;
        InterfaceC1136760fZv bContext = (InterfaceC1136760fZv) obj2;
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return ((AbsBlockComponent) aLambdaS962S0100000_25.l0).LLLFF(pendant, bContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InterfaceC1130430fPi interfaceC1130430fPi = (InterfaceC1130430fPi) aLambdaS962S0100000_25.l0;
        if (interfaceC1130430fPi != null) {
            interfaceC1130430fPi.invoke(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        ((InterfaceC1110020esn) aLambdaS962S0100000_25.l0).callback(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ((FeedTaskGuideCardComponent) aLambdaS962S0100000_25.l0).LJJZ(iIntValue, aweme, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        String strLIZIZ;
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        if (((Boolean) obj).booleanValue()) {
            DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
            DesktopRequestData desktopRequestData = (DesktopRequestData) aLambdaS962S0100000_25.l0;
            desktopAppManager.getClass();
            DesktopAppManager.LJIIZILJ(true, desktopRequestData);
            ALog.i("hotspot_widget", "widget_guide_show");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCanShowHotspotGuide: ");
            if (sceneStrategyData != null) {
                strLIZIZ = sceneStrategyData.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb.append(strLIZIZ);
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgLuckycatIsCollectWidgetMeetFrequencyMethod, isSuccess=");
        sb.append(zBooleanValue);
        ALog.i("UgLuckycatIsCollectWidgetMeetFrequencyMethod", StringBuilderCache.release(sb));
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS962S0100000_25.l0;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1119330f7o.class));
        ((InterfaceC1119330f7o) xBaseModelCreateXModel).setCanShow(Boolean.valueOf(zBooleanValue));
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            DuxImageView duxImageView = ((AssistantWithCommendViewV1) aLambdaS962S0100000_25.l0).g;
            if (duxImageView != null) {
                duxImageView.setImageBitmap(bitmap);
            }
        } else {
            DuxImageView duxImageView2 = ((AssistantWithCommendViewV1) aLambdaS962S0100000_25.l0).g;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f081874);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ALog.i("AssistantWithCommendViewV1", "loadImgResource, success");
            DuxImageView duxImageView = ((AssistantWithCommendViewV1) aLambdaS962S0100000_25.l0).e;
            if (duxImageView != null) {
                duxImageView.setImageBitmap(bitmap);
            }
            ((AssistantWithCommendViewV1) aLambdaS962S0100000_25.l0).b.invoke();
        } else {
            ALog.i("AssistantWithCommendViewV1", "loadImgResource, fail");
            AssistantWithCommendViewV1 assistantWithCommendViewV1 = (AssistantWithCommendViewV1) aLambdaS962S0100000_25.l0;
            DuxImageView duxImageView2 = assistantWithCommendViewV1.e;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f081875);
            }
            assistantWithCommendViewV1.b.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        String track = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(track, "track");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMiniAppStartPlugin failed: ");
        sb.append(iIntValue);
        sb.append(" track:");
        sb.append(track);
        String strRelease = StringBuilderCache.release(sb);
        BdpLogger.e("BdpCustomHostSupportServiceImpl", strRelease);
        ((BdpHostSupportService.PluginCallback) aLambdaS962S0100000_25.l0).onResult(strRelease, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        ((BaseCompatTaskHandler) aLambdaS962S0100000_25.l0).isRequesting = false;
        ((BaseCompatTaskHandler) aLambdaS962S0100000_25.l0).onSubmitFail();
        String tag = ((BaseCompatTaskHandler) aLambdaS962S0100000_25.l0).getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task submit failed");
        sb.append((Integer) obj);
        sb.append(", ");
        sb.append((String) obj2);
        ALog.i(tag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((View) aLambdaS962S0100000_25.l0).setAlpha(1.0f);
        C1135790fYM.LIZIZ.closePendant();
        InterfaceC1134780fWj interfaceC1134780fWjLIZ = C1137150faY.LIZ();
        if (interfaceC1134780fWjLIZ != null) {
            interfaceC1134780fWjLIZ.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        ((C1146940fqL) aLambdaS962S0100000_25.l0).a.setAvatar((Drawable) obj2);
        ((C1146940fqL) aLambdaS962S0100000_25.l0).a.setAvatarInset(UnitUtils.dp2px(0.5d));
        ((C1146940fqL) aLambdaS962S0100000_25.l0).a.setIconBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        DuxAvatar duxAvatar = ((RedPacketDialogPanel) aLambdaS962S0100000_25.l0).LJIILJJIL;
        if (duxAvatar != null) {
            duxAvatar.setAvatar(drawable);
        }
        DuxAvatar duxAvatar2 = ((RedPacketDialogPanel) aLambdaS962S0100000_25.l0).LJIILJJIL;
        if (duxAvatar2 != null) {
            duxAvatar2.setAvatarInset(UnitUtils.dp2px(0.5d));
        }
        DuxAvatar duxAvatar3 = ((RedPacketDialogPanel) aLambdaS962S0100000_25.l0).LJIILJJIL;
        if (duxAvatar3 != null) {
            duxAvatar3.setIconBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        LuckyVideoPlayState luckyVideoPlayState1 = (LuckyVideoPlayState) obj2;
        Intrinsics.checkNotNullParameter((LuckyVideoPlayState) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(luckyVideoPlayState1, "luckyVideoPlayState1");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("播放状态变化");
        sb.append(luckyVideoPlayState1.name());
        C1137170faa.LIZ(3, "FormatTextView", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(luckyVideoPlayState1.name(), "PLAYING")) {
            ((FormatTextView) aLambdaS962S0100000_25.l0).LIZJ();
        } else if (Intrinsics.areEqual(luckyVideoPlayState1.name(), "PAUSED")) {
            ((FormatTextView) aLambdaS962S0100000_25.l0).LIZLLL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) throws JSONException {
        Integer num;
        ?? r5 = (String) obj;
        JSONObject json = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            Object obj3 = json.get("positions");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj3;
            if (json.has("targetPosition")) {
                Object obj4 = json.get("targetPosition");
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                num = (Integer) obj4;
            } else {
                num = null;
            }
            if (r5 != 0) {
                ((Ref.ObjectRef) aLambdaS962S0100000_25.l0).element = r5;
            }
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS962S0100000_25.l0;
            TaskPageAnchorManager taskPageAnchorManager = TaskPageAnchorManager.LIZ;
            objectRef.element = TaskPageAnchorManager.LJFF(num, (String) objectRef.element, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.TaskPageAnchorManager$anchorWithSchema$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("TaskPageAnchorManager", "has Exception");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        HotSearchEntity data;
        List<HotSearchItem> list;
        HotSearchListResponse hotSearchListResponse = (HotSearchListResponse) obj;
        if (((Throwable) obj2) == null && hotSearchListResponse != null && (data = hotSearchListResponse.getData()) != null && (list = data.getList()) != null) {
            Context context = (Context) aLambdaS962S0100000_25.l0;
            ArrayList arrayList = new ArrayList();
            for (HotSearchItem hotSearchItem : list) {
                C1119640f8J c1119640f8J = new C1119640f8J();
                String word = hotSearchItem.getWord();
                Intrinsics.checkNotNullExpressionValue(word, "getWord(...)");
                c1119640f8J.LIZ = word;
                c1119640f8J.LIZJ = hotSearchItem.getLabel();
                String sentenceId = hotSearchItem.getSentenceId();
                Intrinsics.checkNotNullExpressionValue(sentenceId, "getSentenceId(...)");
                c1119640f8J.LIZLLL = sentenceId;
                arrayList.add(c1119640f8J);
            }
            int iMin = Math.min(arrayList.size(), HotspotWidgetAction.l);
            for (int i = 0; i < iMin; i++) {
                ((C1119640f8J) arrayList.get(i)).LIZIZ = i;
            }
            HotspotWidgetAction.f.getClass();
            HotspotWidgetAction.h.storeString("hotspot_search_widget_data", GsonProtectorUtils.toJson(C09E0.LIZ(), arrayList));
            C464620I3t.LIZJ(context, null, AppWidgetKey.HOTSOPT_SEARCH_WIDGET);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        String str = (String) obj;
        final Music music = (Music) obj2;
        if (str != null && !Intrinsics.areEqual(str, "not_set")) {
            C1389830mA6 c1389830mA6 = (C1389830mA6) aLambdaS962S0100000_25.l0;
            if (c1389830mA6.LJFF) {
                synchronized (c1389830mA6) {
                    Iterator it = ((ArrayList) c1389830mA6.LIZLLL).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1389850mA8) it.next()).onCancel();
                    }
                }
            } else {
                final NLETemplateSource nLETemplateSource = new NLETemplateSource(((C1389830mA6) aLambdaS962S0100000_25.l0).LIZIZ, new CutSource(str, CutSourceType.URL), (String) null, 12);
                final C1389830mA6 c1389830mA62 = (C1389830mA6) aLambdaS962S0100000_25.l0;
                nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(c1389830mA62.LIZIZ, null)));
                nLETemplateSource.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(c1389830mA62.LIZIZ));
                nLETemplateSource.LIZ(new NLEPrepareListener() { // from class: X.0eyq
                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onPreSuccess(NLETemplateModel nLETemplateModel) {
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onSuccess(NLETemplateModel nLETemplateModel) {
                        nLETemplateSource.LJFF();
                        if (nLETemplateModel == null) {
                            c1389830mA62.LIZIZ("onSuccess, model is null");
                            return;
                        }
                        C1388330m7g c1388330m7g = new C1388330m7g(nLETemplateModel, music);
                        String templateId = c1389830mA62.LIZ;
                        Intrinsics.checkNotNullParameter(templateId, "templateId");
                        C1140970fgi.LIZ.put(templateId, new SoftReference<>(c1388330m7g));
                        c1389830mA62.LIZJ(c1388330m7g, false);
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onProgress(float f, String str2) {
                        C1389830mA6 c1389830mA63 = c1389830mA62;
                        synchronized (c1389830mA63) {
                            Iterator it2 = ((ArrayList) c1389830mA63.LIZLLL).iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC1389850mA8) it2.next()).onProgress(f);
                            }
                        }
                    }

                    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onError(int i, String str2) {
                        nLETemplateSource.LJFF();
                        C1389830mA6 c1389830mA63 = c1389830mA62;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepare error, code:");
                        sb.append(i);
                        sb.append(", message:{");
                        sb.append(str2);
                        sb.append('}');
                        c1389830mA63.LIZIZ(StringBuilderCache.release(sb));
                    }
                });
                nLETemplateSource.LJ();
            }
        } else {
            C1389830mA6 c1389830mA63 = (C1389830mA6) aLambdaS962S0100000_25.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nleTemplateUrl is not valid:[");
            sb.append(str);
            sb.append(']');
            c1389830mA63.LIZIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.03yg, android.view.View, android.widget.TextView, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS962S0100000_25 aLambdaS962S0100000_25, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key: ");
        sb.append(k);
        sb.append("\n value: ");
        sb.append(v);
        logger.d("CircleResultFragment", StringBuilderCache.release(sb));
        CircleResultFragment circleResultFragment = (CircleResultFragment) aLambdaS962S0100000_25.l0;
        Map<String, C1061103yg> map = circleResultFragment.textViewMap;
        Object obj3 = map.get(k);
        Object obj4 = obj3;
        if (obj3 == null) {
            final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            final AttributeSet attributeSet = null;
            final int i = 0;
            ?? r4 = new AppCompatTextView(applicationContext, attributeSet, i) { // from class: X.03yg
                public String a;
                public String b;

                public final String getResultKey() {
                    return this.a;
                }

                public final String getResultValue() {
                    return this.b;
                }

                public final void setResultKey(String str) {
                    this.a = str;
                }

                public final void setResultValue(String str) {
                    this.b = str;
                    setText(str);
                }

                @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ci.CircleItemTextView", "com_ss_android_ugc_aweme_common_circle_CircleItemTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(applicationContext, attributeSet, i);
                    Intrinsics.checkNotNullParameter(applicationContext, "context");
                    this.a = "";
                }
            };
            r4.setResultKey(k);
            r4.setResultValue(v);
            if (circleResultFragment.textViewMap.size() % 2 == 0) {
                r4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE6E6E6"));
            }
            r4.setPadding(8, 12, 0, 12);
            LinearLayout linearLayout = circleResultFragment.resultViews;
            if (linearLayout != 0) {
                linearLayout.addView((View) r4, new ViewGroup.LayoutParams(-1, -2));
            }
            map.put(k, r4);
            obj4 = r4;
        }
        C1061103yg c1061103yg = (C1061103yg) obj4;
        c1061103yg.setResultKey(k);
        c1061103yg.setResultValue(v);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS962S0100000_25 r20, java.lang.Object r21, java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS962S0100000_25.invoke$0(kotlin.jvm.internal.ALambdaS962S0100000_25, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
