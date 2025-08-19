package kotlin.jvm.internal;

import X.C0GOW;
import X.C0RZS;
import X.C0SG4;
import X.C0TRM;
import X.C1880810yw0;
import X.C2268221DjV;
import X.C417920GKd;
import X.C418680GNb;
import X.C433190Gry;
import X.C434060GtN;
import X.C760180Tl7;
import X.InterfaceC419010GOi;
import X.InterfaceC433860Gt3;
import X.InterfaceC679930Qey;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.infini.AILiveSyncAddTypeAndId;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.property.AigcFixClearEffectCacheError;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.MultiModeAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCLivePhotoEditorNode;
import com.ss.android.ugc.aweme.tools.mvtemplate.ImuseTemplateEntranceService;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS48S0500000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S0500000_9 aLambdaS48S0500000_9) {
        if (!((Ref.BooleanRef) aLambdaS48S0500000_9.l3).element) {
            if (((InterfaceC679930Qey) aLambdaS48S0500000_9.l4).isShowing()) {
                ((InterfaceC679930Qey) aLambdaS48S0500000_9.l4).dismiss();
                ((InterfaceC679930Qey) aLambdaS48S0500000_9.l4).T1(0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFail: e = ");
            sb.append((DetectError) aLambdaS48S0500000_9.l1);
            C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
            ((C0GOW) aLambdaS48S0500000_9.l0).onError((Exception) aLambdaS48S0500000_9.l2, Integer.valueOf(((DetectError) aLambdaS48S0500000_9.l1).getCode()));
            C418680GNb.LIZ("bach_detect", System.currentTimeMillis() - AIGCUgcFusionChecker.LIZ, false, Integer.valueOf(((DetectError) aLambdaS48S0500000_9.l1).getCode()), ((DetectError) aLambdaS48S0500000_9.l1).getMsg());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0500000_9 aLambdaS48S0500000_9) {
        String message;
        if (!((Ref.BooleanRef) aLambdaS48S0500000_9.l3).element) {
            if (((InterfaceC679930Qey) aLambdaS48S0500000_9.l4).isShowing()) {
                ((InterfaceC679930Qey) aLambdaS48S0500000_9.l4).dismiss();
                ((InterfaceC679930Qey) aLambdaS48S0500000_9.l4).T1(0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startLocalCheck: real check, e = ");
            sb.append((Exception) aLambdaS48S0500000_9.l1);
            sb.append(", errorCode = ");
            sb.append((Integer) aLambdaS48S0500000_9.l2);
            C417920GKd.LJI("AIGCUgcFusionChecker", StringBuilderCache.release(sb));
            ((C0GOW) aLambdaS48S0500000_9.l0).onError((Exception) aLambdaS48S0500000_9.l1, (Integer) aLambdaS48S0500000_9.l2);
            long jCurrentTimeMillis = System.currentTimeMillis() - AIGCUgcFusionChecker.LIZ;
            Integer num = (Integer) aLambdaS48S0500000_9.l2;
            Exception exc = (Exception) aLambdaS48S0500000_9.l1;
            if (exc != null) {
                message = exc.getMessage();
            } else {
                message = null;
            }
            C418680GNb.LIZ("bach_detect", jCurrentTimeMillis, false, num, message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S0500000_9 aLambdaS48S0500000_9) {
        if (((Boolean) AILiveSyncAddTypeAndId.LIZ.getValue()).booleanValue()) {
            LivePhotoComposer livePhotoComposer = ((PackComposer) aLambdaS48S0500000_9.l1).getLivePhotoComposer();
            if (livePhotoComposer != null) {
                InfiniPackData data = ((InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0).r5().getData();
                InfiniPackLivePhotoData.Companion.getClass();
                data.setLivePhotoData(C1880810yw0.LIZ(livePhotoComposer));
            }
            ((InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0).RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS232S0300000_9((ClipComposer) aLambdaS48S0500000_9.l3, (InterfaceC741680SwN) aLambdaS48S0500000_9.l2, (PackComposer) aLambdaS48S0500000_9.l1, 90));
            C760180Tl7.LIZ((InterfaceC741680SwN) aLambdaS48S0500000_9.l2);
            if (AigcFixClearEffectCacheError.LIZIZ()) {
                Object objLJII = ((MultiModeAIGCEditUpdateHelper) aLambdaS48S0500000_9.l4).LIZIZ.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) ((InterfaceC419010GOi) objLJII).B41(InfiniSaveDraftApi.class);
                if (infiniSaveDraftApi != null) {
                    infiniSaveDraftApi.tL(true);
                }
                C0SG4 c0sg4LIZJ = ((MultiModeAIGCEditUpdateHelper) aLambdaS48S0500000_9.l4).LIZJ();
                if (c0sg4LIZJ != null) {
                    c0sg4LIZJ.LIZ(((InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0).r5().getData(), DataDiff$Stage.INIT);
                }
            }
        } else {
            LivePhotoComposer livePhotoComposer2 = ((PackComposer) aLambdaS48S0500000_9.l1).getLivePhotoComposer();
            if (livePhotoComposer2 != null) {
                InfiniPackData data2 = ((InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0).r5().getData();
                InfiniPackLivePhotoData.Companion.getClass();
                data2.setLivePhotoData(C1880810yw0.LIZ(livePhotoComposer2));
            }
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0;
            infiniWindowsPreviewApi.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS24S0500000_9((ClipComposer) aLambdaS48S0500000_9.l3, (InterfaceC741680SwN) aLambdaS48S0500000_9.l2, (PackComposer) aLambdaS48S0500000_9.l1, (MultiModeAIGCEditUpdateHelper) aLambdaS48S0500000_9.l4, infiniWindowsPreviewApi, 10));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS48S0500000_9 aLambdaS48S0500000_9) {
        if (((Boolean) AILiveSyncAddTypeAndId.LIZ.getValue()).booleanValue()) {
            LivePhotoComposer livePhotoComposer = ((PackComposer) aLambdaS48S0500000_9.l1).getLivePhotoComposer();
            if (livePhotoComposer != null) {
                InfiniPackData data = ((InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0).r5().getData();
                InfiniPackLivePhotoData.Companion.getClass();
                data.setLivePhotoData(C1880810yw0.LIZ(livePhotoComposer));
            }
            ((InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0).RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS232S0300000_9((ClipComposer) aLambdaS48S0500000_9.l3, (InterfaceC741680SwN) aLambdaS48S0500000_9.l2, (PackComposer) aLambdaS48S0500000_9.l1, 97));
            C760180Tl7.LIZ((InterfaceC741680SwN) aLambdaS48S0500000_9.l2);
            if (AigcFixClearEffectCacheError.LIZIZ()) {
                Object objLJII = ((AIGCLivePhotoEditorNode) aLambdaS48S0500000_9.l4).LIZ.LIZIZ.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) ((InterfaceC419010GOi) objLJII).B41(InfiniSaveDraftApi.class);
                if (infiniSaveDraftApi != null) {
                    infiniSaveDraftApi.tL(true);
                }
                AIGCLivePhotoEditorNode aIGCLivePhotoEditorNode = (AIGCLivePhotoEditorNode) aLambdaS48S0500000_9.l4;
                C0SG4 c0sg4 = (C0SG4) aIGCLivePhotoEditorNode.LJII.getValue(aIGCLivePhotoEditorNode, AIGCLivePhotoEditorNode.LJIIIIZZ[4]);
                if (c0sg4 != null) {
                    c0sg4.LIZ(((InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0).r5().getData(), DataDiff$Stage.INIT);
                }
            }
        } else {
            LivePhotoComposer livePhotoComposer2 = ((PackComposer) aLambdaS48S0500000_9.l1).getLivePhotoComposer();
            if (livePhotoComposer2 != null) {
                InfiniPackData data2 = ((InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0).r5().getData();
                InfiniPackLivePhotoData.Companion.getClass();
                data2.setLivePhotoData(C1880810yw0.LIZ(livePhotoComposer2));
            }
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) aLambdaS48S0500000_9.l0;
            infiniWindowsPreviewApi.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS24S0500000_9((ClipComposer) aLambdaS48S0500000_9.l3, (InterfaceC741680SwN) aLambdaS48S0500000_9.l2, (PackComposer) aLambdaS48S0500000_9.l1, (AIGCLivePhotoEditorNode) aLambdaS48S0500000_9.l4, infiniWindowsPreviewApi, 12));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS48S0500000_9 aLambdaS48S0500000_9) {
        String musicId;
        ImuseTemplateEntranceService.LIZ((NewMvItem) aLambdaS48S0500000_9.l2, (Bundle) aLambdaS48S0500000_9.l1);
        C433190Gry c433190Gry = C433190Gry.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startChooseMediaAlbumForMv, mvItem = ");
        sb.append((NewMvItem) aLambdaS48S0500000_9.l2);
        ToolsLogUtil.i(c433190Gry, "ImuseTemplateEntranceService", StringBuilderCache.release(sb));
        C0RZS c0rzsLJIILLIIL = C2268221DjV.LIZ().LJIILLIIL();
        Intent intent = new Intent();
        intent.putExtras((Bundle) aLambdaS48S0500000_9.l1);
        C0TRM.LJIIIIZZ(intent);
        Parcelable parcelableCreateShortVideoContextFromIntent = c0rzsLJIILLIIL.createShortVideoContextFromIntent(intent);
        Intrinsics.checkNotNull(parcelableCreateShortVideoContextFromIntent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
        final ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableCreateShortVideoContextFromIntent;
        shortVideoContext.e6 = "feed_mv_detail";
        ImuseTemplateEntranceService.LIZIZ(shortVideoContext, String.valueOf(((NewMvItem) aLambdaS48S0500000_9.l2).getId()));
        RecordPresetResource recordPresetResource = shortVideoContext.L1;
        if (recordPresetResource != null) {
            musicId = recordPresetResource.getMusicId();
        } else {
            musicId = null;
        }
        shortVideoContext.d = musicId;
        final Activity activity = (Activity) aLambdaS48S0500000_9.l0;
        final NewMvItem newMvItem = (NewMvItem) aLambdaS48S0500000_9.l2;
        final Bundle bundle = (Bundle) aLambdaS48S0500000_9.l1;
        final Function0 function0 = (Function0) aLambdaS48S0500000_9.l4;
        final Function2 function2 = (Function2) aLambdaS48S0500000_9.l3;
        C434060GtN.LIZ(activity, new InterfaceC433860Gt3() { // from class: X.0GrW
            @Override // X.InterfaceC433860Gt3
            public final void LIZ() {
                String string = activity.getApplicationContext().getString(R.string.__res_0x7f1166c4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), string);
                Function2<Integer, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(-2, string);
                }
            }

            @Override // X.InterfaceC433860Gt3
            public final void LIZIZ() {
                Effect effect;
                Effect effect2;
                MvThemeData mvThemeData = new MvThemeData();
                OldMvDataItem oldMvDataItem = newMvItem.getOldMvDataItem();
                String effectId = null;
                if (oldMvDataItem != null) {
                    effect = oldMvDataItem.getEffect();
                } else {
                    effect = null;
                }
                mvThemeData.LJFF(effect);
                mvThemeData.y = String.valueOf(newMvItem.getId());
                mvThemeData.A = true;
                OldMvDataItem oldMvDataItem2 = newMvItem.getOldMvDataItem();
                if (oldMvDataItem2 != null && (effect2 = oldMvDataItem2.getEffect()) != null) {
                    effectId = effect2.getEffectId();
                }
                mvThemeData.z = effectId;
                C433890Gt6.LIZ(activity, mvThemeData, shortVideoContext, bundle);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S0500000_9(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, InterfaceC679930Qey interfaceC679930Qey, Exception exc, Integer num, C0GOW<List<AICreationCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l3 = booleanRef;
        this.l4 = booleanRef2;
        this.l1 = interfaceC679930Qey;
        this.l2 = exc;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S0500000_9(NewMvItem newMvItem, NewMvItem newMvItem2, Bundle bundle, Activity activity, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l2 = newMvItem;
        this.l1 = newMvItem2;
        this.l0 = bundle;
        this.l4 = activity;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0500000_9(PackComposer packComposer, InfiniWindowsPreviewApi infiniWindowsPreviewApi, InterfaceC741680SwN interfaceC741680SwN, MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper, ClipComposer clipComposer, int i) {
        super(0);
        this.$t = i;
        this.l1 = packComposer;
        this.l0 = infiniWindowsPreviewApi;
        this.l2 = interfaceC741680SwN;
        this.l4 = multiModeAIGCEditUpdateHelper;
        this.l3 = clipComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0500000_9(PackComposer packComposer, InfiniWindowsPreviewApi infiniWindowsPreviewApi, InterfaceC741680SwN interfaceC741680SwN, AIGCLivePhotoEditorNode aIGCLivePhotoEditorNode, ClipComposer clipComposer, int i) {
        super(0);
        this.$t = i;
        this.l1 = packComposer;
        this.l0 = infiniWindowsPreviewApi;
        this.l2 = interfaceC741680SwN;
        this.l4 = aIGCLivePhotoEditorNode;
        this.l3 = clipComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S0500000_9(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, InterfaceC679930Qey interfaceC679930Qey, DetectError detectError, C0GOW<List<AICreationCheckResult>> c0gow, Exception exc) {
        super(0);
        this.$t = exc;
        this.l3 = booleanRef;
        this.l4 = booleanRef2;
        this.l1 = interfaceC679930Qey;
        this.l0 = detectError;
        this.l2 = c0gow;
    }
}
