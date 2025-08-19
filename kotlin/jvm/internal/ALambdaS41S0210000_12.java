package kotlin.jvm.internal;

import X.C0K3V;
import X.C0KKS;
import X.C0L4B;
import X.C0L8H;
import X.C0L8I;
import X.C0LFG;
import X.C530360KkJ;
import X.C530420KkP;
import X.C534140KqP;
import X.C543230LCc;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut.CrossDiversionDeeplinkRouter;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.external.ability.CheckException;
import com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult;
import com.ss.android.ugc.aweme.external.ability.MediaImportLimitHelper;
import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.InputMediaInfo;
import com.ss.android.ugc.aweme.ml.video.channel.pad.MLVideoTabLandingRouterListener;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.MusicDsl;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditorDSL;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Text;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.images.ImageJumpHelper;
import com.ss.android.ugc.aweme.tools.external.forward.FowardUtilKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.ss.ugc.aweme.sticker.HashtagStickerConfig;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS41S0210000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(Context context, C534140KqP c534140KqP, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = c534140KqP;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(Context context, Intent intent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = intent;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(ImageJumpHelper imageJumpHelper, Activity activity, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageJumpHelper;
        this.l0 = activity;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(ShareImageToStoryModel shareImageToStoryModel, C0L8I c0l8i, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareImageToStoryModel;
        this.l0 = c0l8i;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0210000_12(List list, List<String> list2, Music music, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = list;
        this.l0 = list2;
        this.z2 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(boolean z, C0L8H c0l8h, ShareVideoToStoryModel shareVideoToStoryModel, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = c0l8h;
        this.l0 = shareVideoToStoryModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onIntentTransient(new ALambdaS41S0210000_12((ImageJumpHelper) aLambdaS41S0210000_12.l1, (Activity) aLambdaS41S0210000_12.l0, aLambdaS41S0210000_12.z2, 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS41S0210000_12((ImageJumpHelper) aLambdaS41S0210000_12.l1, (Activity) aLambdaS41S0210000_12.l0, aLambdaS41S0210000_12.z2, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        IExternalService service = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        final Context context = (Context) aLambdaS41S0210000_12.l0;
        final Intent intent = (Intent) aLambdaS41S0210000_12.l1;
        final boolean z = aLambdaS41S0210000_12.z2;
        service.asyncService(context, "AVStoryService", new SimpleServiceLoadCallback() { // from class: X.0JZ6
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service2, long j) {
                Intrinsics.checkNotNullParameter(service2, "service");
                if (!intent.hasExtra("creation_id")) {
                    intent.putExtra("creation_id", UUID.randomUUID().toString());
                }
                service2.uiService().storyService().launchStoryRecordActivityNew(context, intent, z);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setComponentLoadMode(ComponentLoadMode.INCREASE);
        editor.feature(new ALambdaS62S0210000_38((XPoiCreationEditMethod) aLambdaS41S0210000_12.l1, (C0KKS) aLambdaS41S0210000_12.l0, aLambdaS41S0210000_12.z2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.m963import(new ALambdaS896S0100000_12((List) aLambdaS41S0210000_12.l1, (List<String>) 837));
        videoComposer.music(new ALambdaS82S0110000_12((Music) aLambdaS41S0210000_12.l0, aLambdaS41S0210000_12.z2, 23));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC679930Qey interfaceC679930Qey = ((ImageJumpHelper) aLambdaS41S0210000_12.l1).LIZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        if (!((Activity) aLambdaS41S0210000_12.l0).isFinishing()) {
            ((Activity) aLambdaS41S0210000_12.l0).finish();
        }
        if (aLambdaS41S0210000_12.z2) {
            it.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        Intent it = (Intent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC679930Qey interfaceC679930Qey = ((ImageJumpHelper) aLambdaS41S0210000_12.l1).LIZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        if (!((Activity) aLambdaS41S0210000_12.l0).isFinishing()) {
            ((Activity) aLambdaS41S0210000_12.l0).finish();
        }
        if (aLambdaS41S0210000_12.z2) {
            it.putExtra("extra_publish_no_landing_stack", PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.landingStrategy(AFLambdaS365S0000000_12.get$arr$(226));
        publish.text(new ALambdaS41S0210000_12((Context) aLambdaS41S0210000_12.l0, (C534140KqP) aLambdaS41S0210000_12.l1, aLambdaS41S0210000_12.z2, 1));
        publish.anchor(new ALambdaS82S0110000_12((C534140KqP) aLambdaS41S0210000_12.l1, aLambdaS41S0210000_12.z2, 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        PublishConfig publishConfig = (PublishConfig) obj;
        Intrinsics.checkNotNullParameter(publishConfig, "$this$publishConfig");
        publishConfig.text(new ALambdaS41S0210000_12((Context) aLambdaS41S0210000_12.l0, (C534140KqP) aLambdaS41S0210000_12.l1, aLambdaS41S0210000_12.z2, 4));
        publishConfig.commerceAnchor(new ALambdaS82S0110000_12((C534140KqP) aLambdaS41S0210000_12.l1, aLambdaS41S0210000_12.z2, 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        final C0K3V info = (C0K3V) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        if (!((ObservableEmitter) aLambdaS41S0210000_12.l1).isDisposed()) {
            if (aLambdaS41S0210000_12.z2) {
                final Context context = (Context) aLambdaS41S0210000_12.l0;
                C530420KkP.LIZIZ(new Runnable() { // from class: X.0K3W
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1403505Uo.LIZIZ(context, info.LJ, 1000, (int) MediaImportLimitHelper.LJI, -1);
                    }
                });
            }
            ((ObservableEmitter) aLambdaS41S0210000_12.l1).onError(new CheckException(InternalCheckErrResult.VIDEO_IMPORT_ILLEGAL));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        if (!TextUtils.isEmpty((String) obj)) {
            ((MLVideoTabLandingRouterListener) aLambdaS41S0210000_12.l1).LIZIZ(aLambdaS41S0210000_12.z2);
        }
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS41S0210000_12.l0).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        String str;
        CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter = (CrossDiversionDeeplinkRouter) aLambdaS41S0210000_12.l1;
        C543230LCc c543230LCc = crossDiversionDeeplinkRouter.crossDiversionParams;
        String str2 = null;
        if (c543230LCc != null) {
            str = c543230LCc.LIZ;
        } else {
            str = null;
        }
        if (crossDiversionDeeplinkRouter.canAccessVideo(str)) {
            ((CrossDiversionDeeplinkRouter) aLambdaS41S0210000_12.l1).enterEditPage((Context) aLambdaS41S0210000_12.l0, aLambdaS41S0210000_12.z2);
        } else {
            Context context = (Context) aLambdaS41S0210000_12.l0;
            if (context != null) {
                CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter2 = (CrossDiversionDeeplinkRouter) aLambdaS41S0210000_12.l1;
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                C543230LCc c543230LCc2 = crossDiversionDeeplinkRouter2.crossDiversionParams;
                if (c543230LCc2 != null) {
                    str2 = c543230LCc2.LJ;
                }
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context, str2, null, null, 0, false, null, false, 252, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS41S0210000_12((ShareImageToStoryModel) aLambdaS41S0210000_12.l1, aLambdaS41S0210000_12.z2, (C0L8I) aLambdaS41S0210000_12.l0, 19)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12((C0L8I) aLambdaS41S0210000_12.l0, (ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 367)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 1038)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS896S0100000_12((C534140KqP) aLambdaS41S0210000_12.l1, 193)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS41S0210000_12((Context) aLambdaS41S0210000_12.l0, (C534140KqP) aLambdaS41S0210000_12.l1, aLambdaS41S0210000_12.z2, 2)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((C534140KqP) aLambdaS41S0210000_12.l1, 195)));
        creation.setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(228)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.setStory(false);
        videoComposer.setLandingBack(false);
        videoComposer.setNotSaveDraft(true);
        videoComposer.setFrom(ComposerFrom.ORDER_SHOW);
        videoComposer.music(AFLambdaS365S0000000_12.get$arr$(230));
        videoComposer.publishConfig(new ALambdaS41S0210000_12((Context) aLambdaS41S0210000_12.l0, (C534140KqP) aLambdaS41S0210000_12.l1, aLambdaS41S0210000_12.z2, 5));
        videoComposer.uiConfig(AFLambdaS413S0000000_53.get$arr$(264));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        MusicDsl music = (MusicDsl) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        C0LFG c0lfg = ((ShareDataWrapService) aLambdaS41S0210000_12.l1).LIZIZ.LJJJIL;
        if (c0lfg == null) {
            if (aLambdaS41S0210000_12.z2) {
                music.setAuto(true);
                music.setStrategy(MusicConfigStrategy.Hot);
            } else {
                music.setAuto(false);
                music.setStrategy(MusicConfigStrategy.NoneMusic);
            }
        } else {
            music.setMusicId(c0lfg.LIZ);
            music.setStart(Float.valueOf(c0lfg.LIZIZ));
            Boolean bool = Boolean.FALSE;
            music.setMute(bool);
            music.setStrategy(MusicConfigStrategy.Specify);
            if (((BaseShareContext) aLambdaS41S0210000_12.l0).mTargetSceneType == 2) {
                music.setPostDownload(bool);
            }
        }
        music.setShowMusicCapsule(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        StringBuilder sb = new StringBuilder();
        sb.append(C0L4B.LIZ((int) ((C534140KqP) aLambdaS41S0210000_12.l1).LJII, (Context) aLambdaS41S0210000_12.l0));
        sb.append("，");
        if (!aLambdaS41S0210000_12.z2 && ((C534140KqP) aLambdaS41S0210000_12.l1).LJFF.length() > 0) {
            sb.append(((C534140KqP) aLambdaS41S0210000_12.l1).LJFF);
            sb.append(System.getProperty("，"));
        }
        sb.append(((C534140KqP) aLambdaS41S0210000_12.l1).LJI);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(((Context) aLambdaS41S0210000_12.l0).getString(R.string.__res_0x7f111778));
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(string);
        sb3.append(strRelease);
        text.setBody(StringBuilderCache.release(sb3));
        text.hashtagMarker(new ALambdaS34S2100000_12(string, strRelease, (Context) aLambdaS41S0210000_12.l0, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        String mediaPath;
        InputMediaInfo inputMediaInfo;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        List<InputMediaInfo> editMediaList = ((IMStartEditPageParam) aLambdaS41S0210000_12.l1).getEditMediaList();
        if (editMediaList != null && (inputMediaInfo = (InputMediaInfo) CollectionsKt___CollectionsKt.firstOrNull((List) editMediaList)) != null) {
            mediaPath = inputMediaInfo.getMediaPath();
        } else {
            mediaPath = null;
        }
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(mediaPath, 155)));
        InfiniIMShareModel infiniIMShareModel = new InfiniIMShareModel(false, false, false, false, false, new HashMap(), null, null, null, null, null, null, null, null, 0, null, false, false, false, false, false, null, null, null, null, null, false, null, false, (IMStartEditPageParam) aLambdaS41S0210000_12.l1);
        creation.setBizData(CreationDslKt.bizData(new ALambdaS485S0200000_12((IMStartEditPageParam) aLambdaS41S0210000_12.l1, infiniIMShareModel, 321)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS82S0110000_12(infiniIMShareModel, aLambdaS41S0210000_12.z2, 27)));
        creation.setFlowConfig(CreationDslKt.flowConfig(new ALambdaS896S0100000_12((Function1) aLambdaS41S0210000_12.l0, (Function1<? super Long, Unit>) 943)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        Text text = (Text) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        StringBuilder sb = new StringBuilder();
        sb.append(C0L4B.LIZ((int) ((C534140KqP) aLambdaS41S0210000_12.l1).LJII, (Context) aLambdaS41S0210000_12.l0));
        sb.append("，");
        if (!aLambdaS41S0210000_12.z2 && ((C534140KqP) aLambdaS41S0210000_12.l1).LJFF.length() > 0) {
            sb.append(((C534140KqP) aLambdaS41S0210000_12.l1).LJFF);
            sb.append(System.getProperty("，"));
        }
        sb.append(((C534140KqP) aLambdaS41S0210000_12.l1).LJI);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(((Context) aLambdaS41S0210000_12.l0).getString(R.string.__res_0x7f111778));
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(string);
        sb3.append(strRelease);
        text.setBody(StringBuilderCache.release(sb3));
        text.hashtagMarker(new ALambdaS34S2100000_12(string, strRelease, (Context) aLambdaS41S0210000_12.l0, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        boolean zBooleanValue;
        String creationId;
        CanvasNewStyleConfig canvasNewStyleConfig;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        Boolean asStory = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getAsStory();
        if (asStory != null) {
            zBooleanValue = asStory.booleanValue();
        } else {
            zBooleanValue = true;
        }
        videoComposer.setStory(zBooleanValue);
        if (!TextUtils.isEmpty(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getDynamicLayout())) {
            CanvasNewStyleConfig canvasNewStyleConfig2 = ((C0L8I) aLambdaS41S0210000_12.l0).LJIIIIZZ;
            if (canvasNewStyleConfig2 != null) {
                canvasNewStyleConfig2.setLayoutVersion(LayoutVersion.DYNAMIC_LAYOUT);
            }
            ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) aLambdaS41S0210000_12.l1;
            shareImageToStoryModel.setCustomLayout(FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(GsonUtil.fromJson(shareImageToStoryModel.getDynamicLayout(), Object.class))));
        }
        if (!TextUtils.isEmpty(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getCustomLayout()) && (canvasNewStyleConfig = ((C0L8I) aLambdaS41S0210000_12.l0).LJIIIIZZ) != null) {
            canvasNewStyleConfig.setCustomLayout(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getCustomLayout());
        }
        if (!TextUtils.isEmpty(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromKey()) && !TextUtils.isEmpty(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromType())) {
            ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getExtraInfo().put("share_from_key", ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromKey());
            ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getExtraInfo().put("share_from_type", ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromType());
        }
        videoComposer.canvas(new ALambdaS485S0200000_12((C0L8I) aLambdaS41S0210000_12.l0, (ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 351));
        videoComposer.music(new ALambdaS896S0100000_12((ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 1022));
        List<HashtagStickerConfig> hashTagStickerConfigs = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getHashTagStickerConfigs();
        if (hashTagStickerConfigs != null) {
            Iterator<T> it = hashTagStickerConfigs.iterator();
            while (it.hasNext()) {
                videoComposer.hashTagSticker(new ALambdaS896S0100000_12((HashtagStickerConfig) it.next(), 1023));
            }
        }
        List<TextStickerConfig> textStickerConfigs = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getTextStickerConfigs();
        if (textStickerConfigs != null) {
            ShareImageToStoryModel shareImageToStoryModel2 = (ShareImageToStoryModel) aLambdaS41S0210000_12.l1;
            for (TextStickerConfig textStickerConfig : textStickerConfigs) {
                if (textStickerConfig.getText().length() != 0) {
                    if (FowardUtilKt.LJI(textStickerConfig)) {
                        videoComposer.textSticker(new ALambdaS485S0200000_12(textStickerConfig, shareImageToStoryModel2, 352));
                    } else {
                        videoComposer.textSticker(new ALambdaS485S0200000_12(textStickerConfig, shareImageToStoryModel2, 353));
                    }
                }
            }
        }
        C0L8I c0l8i = (C0L8I) aLambdaS41S0210000_12.l0;
        if (c0l8i.LJIIL && !TextUtils.isEmpty(c0l8i.LJIIIZ)) {
            videoComposer.textSticker(new ALambdaS485S0200000_12((C0L8I) aLambdaS41S0210000_12.l0, (ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 354));
        } else if (((C0L8I) aLambdaS41S0210000_12.l0).LJIIIIZZ.getAnimPath().length() == 0) {
            videoComposer.textSticker(new ALambdaS485S0200000_12((C0L8I) aLambdaS41S0210000_12.l0, (ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 355));
        }
        videoComposer.subtitle(new ALambdaS896S0100000_12((C0L8I) aLambdaS41S0210000_12.l0, 1024));
        videoComposer.mob(new ALambdaS82S0110000_12(aLambdaS41S0210000_12.z2, (ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 29));
        videoComposer.publishConfig(new ALambdaS896S0100000_12((ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 1027));
        BizData bizdata = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getBizdata();
        String creationId2 = null;
        if (bizdata != null) {
            creationId = bizdata.getCreationId();
        } else {
            creationId = null;
        }
        if (!TextUtils.isEmpty(creationId)) {
            BizData bizdata2 = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getBizdata();
            if (bizdata2 != null) {
                creationId2 = bizdata2.getCreationId();
            }
            Intrinsics.checkNotNull(creationId2);
            videoComposer.setCreationId(creationId2);
        }
        videoComposer.bizData(new ALambdaS485S0200000_12((C0L8I) aLambdaS41S0210000_12.l0, (ShareImageToStoryModel) aLambdaS41S0210000_12.l1, 350));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        int i;
        String str;
        Map<String, String> publishTrackJson;
        Map<String, String> coreTrackParams;
        Map map;
        String str2;
        com.ss.android.ugc.aweme.services.social.composer.slabs.BizData bizData = (com.ss.android.ugc.aweme.services.social.composer.slabs.BizData) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        String str3 = null;
        if (aLambdaS41S0210000_12.z2) {
            str3 = "music";
        }
        bizData.setGroupType(str3);
        bizData.setStorySourceType(Integer.valueOf(((C0L8H) aLambdaS41S0210000_12.l1).LJ));
        Map<String, String> extraInfo = ((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getExtraInfo();
        int length = 0;
        if (extraInfo != null && (str2 = extraInfo.get("open_platform_client_key")) != null && !StringsKt__StringsKt.isBlank(str2)) {
            i = 29;
        } else if (((C0L8H) aLambdaS41S0210000_12.l1).LJIIIZ) {
            i = 9;
        } else {
            i = 10;
        }
        bizData.setCategoryDA(Integer.valueOf(i));
        bizData.setSocialExpress(7);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String unmodifiablePublishParams = ((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getUnmodifiablePublishParams();
        if (unmodifiablePublishParams != null) {
            ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS41S0210000_12.l0;
            try {
                for (Object obj2 : JsonExtKt.toList(new JSONArray(new JSONObject(unmodifiablePublishParams).get("related_review_content").toString()))) {
                    if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                        linkedHashMap.put(Integer.valueOf(Integer.parseInt(String.valueOf(map.get("biz")))), String.valueOf(map.get(MiPushMessage.KEY_CONTENT)));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.AwemeShareVideoComposerKt$getAwemeShareViewComposer$1$9", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C530360KkJ c530360KkJ = C530360KkJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("related_review_content parse error: ");
                sb.append(shareVideoToStoryModel.getUnmodifiablePublishParams());
                ToolsLogUtil.e(c530360KkJ, StringBuilderCache.release(sb));
            }
        }
        bizData.setMusicSelectedFrom("others_share");
        String str4 = "";
        if (!linkedHashMap.containsKey(5)) {
            String relatedReviewContent = ((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getRelatedReviewContent();
            if (relatedReviewContent == null) {
                relatedReviewContent = "";
            }
            linkedHashMap.put(5, relatedReviewContent);
        }
        bizData.setRelatedReviewContents(linkedHashMap);
        if (Intrinsics.areEqual(ProfileManager.VERSION, ((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getShareFromType())) {
            bizData.setShareFrom(((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getShareFromKey());
        } else if ("10".equals(((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getShareFromType()) || "10".equals(((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getShareFromType())) {
            Map<String, String> extraInfo2 = ((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getExtraInfo();
            if (extraInfo2 != null && (str = extraInfo2.get("origin_item_id")) != null) {
                str4 = str;
            }
            bizData.setShareFrom(str4);
        }
        com.ss.ugc.aweme.creation.Activity activity = ((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getActivity();
        if (activity != null) {
            com.ss.ugc.aweme.creation.Activity activity2 = new com.ss.ugc.aweme.creation.Activity(null, null, null, null);
            activity2.setActivityVideoType(activity.getActivityVideoType());
            activity2.setActivityMobJson(activity.getActivityMobJson());
            activity2.setActivityExtraJson(activity.getActivityExtraJson());
            activity2.setActivityFeedJson(activity.getActivityFeedJson());
            bizData.setActivity(activity2);
        }
        BizData bizdata = ((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getBizdata();
        if (bizdata == null) {
            bizdata = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        bizData.setExternalBizData(bizdata);
        BizData externalBizData = bizData.getExternalBizData();
        if (externalBizData != null && (coreTrackParams = externalBizData.getCoreTrackParams()) != null) {
            coreTrackParams.put("is_from_share", ProfileManager.VERSION);
            coreTrackParams.put("share_to_story_type", UGCMonitor.TYPE_VIDEO);
        }
        BizData externalBizData2 = bizData.getExternalBizData();
        if (externalBizData2 != null && (publishTrackJson = externalBizData2.getPublishTrackJson()) != null) {
            String publishTitle = ((ShareVideoToStoryModel) aLambdaS41S0210000_12.l0).getPublishTitle();
            if (publishTitle != null) {
                length = publishTitle.length();
            }
            publishTrackJson.put("caption_text_num", String.valueOf(length));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS41S0210000_12 aLambdaS41S0210000_12, Object obj) {
        String creationId;
        String shootWay;
        int i;
        Map<String, String> publishTrackJson;
        Map<String, String> coreTrackParams;
        String str;
        Map map;
        String str2;
        Map<String, String> passThrough;
        String creationId2;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        BizData bizdata = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getBizdata();
        String shootWay2 = null;
        if (bizdata != null) {
            creationId = bizdata.getCreationId();
        } else {
            creationId = null;
        }
        if (!TextUtils.isEmpty(creationId)) {
            BizData bizdata2 = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getBizdata();
            if (bizdata2 != null) {
                creationId2 = bizdata2.getCreationId();
            } else {
                creationId2 = null;
            }
            Intrinsics.checkNotNull(creationId2);
            bizData.setCreationId(creationId2);
        }
        Boolean asStory = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getAsStory();
        if (asStory == null) {
            asStory = Boolean.TRUE;
        }
        bizData.setStory(asStory);
        bizData.setContentType("share");
        if (aLambdaS41S0210000_12.z2) {
            shootWay2 = "share_button_long_press";
        } else if (Intrinsics.areEqual(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getEnterFrom(), "flashback")) {
            shootWay2 = "self_share";
        } else if (Intrinsics.areEqual(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getEnterFrom(), "live")) {
            shootWay2 = "live_share";
        } else {
            BizData bizdata3 = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getBizdata();
            if (bizdata3 != null) {
                shootWay = bizdata3.getShootWay();
            } else {
                shootWay = null;
            }
            if (!TextUtils.isEmpty(shootWay)) {
                BizData bizdata4 = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getBizdata();
                if (bizdata4 != null) {
                    shootWay2 = bizdata4.getShootWay();
                }
                Intrinsics.checkNotNull(shootWay2);
            } else {
                shootWay2 = "others_share";
            }
        }
        bizData.setShootWay(shootWay2);
        String contentSource = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getContentSource();
        String str3 = "";
        if (contentSource == null) {
            contentSource = "";
        }
        bizData.setContentSource(contentSource);
        bizData.setEnterFrom(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getEnterFrom());
        String enterMethod = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getEnterMethod();
        if (enterMethod == null) {
            enterMethod = "";
        }
        bizData.setEnterMethod(enterMethod);
        String shootEnterFrom = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShootEnterFrom();
        if (shootEnterFrom == null) {
            shootEnterFrom = "";
        }
        bizData.setShootEnterFrom(shootEnterFrom);
        bizData.setOwnVideo(Boolean.valueOf(Intrinsics.areEqual(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getExtraInfo().get("authorUid"), AccountProxyService.userService().getCurUserId())));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) aLambdaS41S0210000_12.l1;
        if (!TextUtils.isEmpty(shareImageToStoryModel.getUnmodifiablePublishParams())) {
            String unmodifiablePublishParams = shareImageToStoryModel.getUnmodifiablePublishParams();
            Intrinsics.checkNotNull(unmodifiablePublishParams);
            linkedHashMap.put("vs_extra", unmodifiablePublishParams);
        }
        BizData bizdata5 = shareImageToStoryModel.getBizdata();
        if (bizdata5 != null && (passThrough = bizdata5.getPassThrough()) != null) {
            String str4 = passThrough.get("is_share_from_share");
            String str5 = "0";
            if (str4 == null) {
                str4 = "0";
            }
            linkedHashMap.put("is_share_from_share", str4);
            String str6 = passThrough.get("is_from_slide");
            if (str6 != null) {
                str5 = str6;
            }
            linkedHashMap.put("is_from_slide", str5);
        }
        bizData.setPassThrough(linkedHashMap);
        bizData.setSocialExpress(11);
        bizData.setStorySourceType(Integer.valueOf(((C0L8I) aLambdaS41S0210000_12.l0).LJFF));
        Map<String, String> extraInfo = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getExtraInfo();
        int length = 0;
        if (extraInfo != null && (str2 = extraInfo.get("open_platform_client_key")) != null && !StringsKt__StringsKt.isBlank(str2)) {
            i = 29;
        } else if (((C0L8I) aLambdaS41S0210000_12.l0).LJIIL) {
            i = 9;
        } else {
            i = 10;
        }
        bizData.setCategoryDa(Integer.valueOf(i));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String unmodifiablePublishParams2 = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getUnmodifiablePublishParams();
        if (unmodifiablePublishParams2 != null) {
            ShareImageToStoryModel shareImageToStoryModel2 = (ShareImageToStoryModel) aLambdaS41S0210000_12.l1;
            try {
                for (Object obj2 : JsonExtKt.toList(new JSONArray(new JSONObject(unmodifiablePublishParams2).get("related_review_content").toString()))) {
                    if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
                        linkedHashMap2.put(Integer.valueOf(Integer.parseInt(String.valueOf(map.get("biz")))), String.valueOf(map.get(MiPushMessage.KEY_CONTENT)));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.ph.PhotosShareSingleImageComposerKt$getPhotosShareViewComposerNew$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C530360KkJ c530360KkJ = C530360KkJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("related_review_content parse error: ");
                sb.append(shareImageToStoryModel2.getUnmodifiablePublishParams());
                ToolsLogUtil.e(c530360KkJ, StringBuilderCache.release(sb));
            }
        }
        if (!linkedHashMap2.containsKey(5)) {
            String relatedReviewContent = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getRelatedReviewContent();
            if (relatedReviewContent == null) {
                relatedReviewContent = "";
            }
            linkedHashMap2.put(5, relatedReviewContent);
        }
        bizData.setRelatedReviewContents(linkedHashMap2);
        if (!Intrinsics.areEqual(ProfileManager.VERSION, ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromType()) && !Intrinsics.areEqual("17", ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromType())) {
            if ("10".equals(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromType()) || "10".equals(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromType())) {
                Map<String, String> extraInfo2 = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getExtraInfo();
                if (extraInfo2 != null && (str = extraInfo2.get("origin_item_id")) != null) {
                    str3 = str;
                }
                bizData.setShareFrom(str3);
            }
        } else {
            bizData.setShareFrom(((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getShareFromKey());
        }
        com.ss.ugc.aweme.creation.Activity activity = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getActivity();
        if (activity != null) {
            com.ss.ugc.aweme.creation.Activity activity2 = new com.ss.ugc.aweme.creation.Activity(null, null, null, null);
            activity2.setActivityVideoType(activity.getActivityVideoType());
            activity2.setActivityMobJson(activity.getActivityMobJson());
            activity2.setActivityExtraJson(activity.getActivityExtraJson());
            activity2.setActivityFeedJson(activity.getActivityFeedJson());
            bizData.setActivity(activity2);
        }
        BizData bizdata6 = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getBizdata();
        if (bizdata6 == null) {
            bizdata6 = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        bizData.setExternalBizData(bizdata6);
        BizData externalBizData = bizData.getExternalBizData();
        if (externalBizData != null && (coreTrackParams = externalBizData.getCoreTrackParams()) != null) {
            coreTrackParams.put("is_from_share", ProfileManager.VERSION);
            if (!coreTrackParams.containsKey("share_to_story_type")) {
                coreTrackParams.put("share_to_story_type", "image");
            }
        }
        BizData externalBizData2 = bizData.getExternalBizData();
        if (externalBizData2 != null && (publishTrackJson = externalBizData2.getPublishTrackJson()) != null) {
            String publishTitle = ((ShareImageToStoryModel) aLambdaS41S0210000_12.l1).getPublishTitle();
            if (publishTitle != null) {
                length = publishTitle.length();
            }
            publishTrackJson.put("caption_text_num", String.valueOf(length));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0210000_12(MLVideoTabLandingRouterListener mLVideoTabLandingRouterListener, MLVideoTabLandingRouterListener mLVideoTabLandingRouterListener2, boolean z, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = mLVideoTabLandingRouterListener;
        this.z2 = mLVideoTabLandingRouterListener2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(ShareDataWrapService shareDataWrapService, boolean z, BaseShareContext baseShareContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareDataWrapService;
        this.z2 = z;
        this.l0 = baseShareContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(ShareImageToStoryModel shareImageToStoryModel, boolean z, C0L8I c0l8i, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareImageToStoryModel;
        this.z2 = z;
        this.l0 = c0l8i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0210000_12(ObservableEmitter observableEmitter, ObservableEmitter<Boolean> observableEmitter2, boolean z, Context context) {
        super(1);
        this.$t = context;
        this.l1 = observableEmitter;
        this.z2 = observableEmitter2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS41S0210000_12(IMStartEditPageParam iMStartEditPageParam, IMStartEditPageParam iMStartEditPageParam2, boolean z, Function1<? super FlowEditorDSL, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = iMStartEditPageParam;
        this.z2 = iMStartEditPageParam2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter, Context context, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = crossDiversionDeeplinkRouter;
        this.l0 = context;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(XPoiCreationEditMethod xPoiCreationEditMethod, C0KKS c0kks, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = xPoiCreationEditMethod;
        this.l0 = c0kks;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S0210000_12(C534140KqP c534140KqP, Context context, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c534140KqP;
        this.l0 = context;
        this.z2 = z;
    }
}
