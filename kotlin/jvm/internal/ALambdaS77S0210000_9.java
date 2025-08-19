package kotlin.jvm.internal;

import X.C2268221DjV;
import X.C416000GCt;
import X.C426320Ggt;
import X.C750130TNw;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public class ALambdaS77S0210000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S0210000_9 aLambdaS77S0210000_9) {
        ((IDraftDataWatcher.DraftDataCallback) aLambdaS77S0210000_9.l1).onDraftDelete((List) aLambdaS77S0210000_9.l0, aLambdaS77S0210000_9.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S0210000_9 aLambdaS77S0210000_9) {
        ((ComposerServiceImpl) aLambdaS77S0210000_9.l1).LJIIIZ();
        if (!aLambdaS77S0210000_9.z2) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f111e56, ((Activity) aLambdaS77S0210000_9.l0).getApplicationContext());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS77S0210000_9 aLambdaS77S0210000_9) {
        if (!C416000GCt.LIZ()) {
            final AwemeDraft awemeDraftLIZLLL = C750130TNw.LIZLLL(((ImageEditingRootScene) aLambdaS77S0210000_9.l1).LLLIIL());
            awemeDraftLIZLLL.LJIIJ(System.currentTimeMillis());
            C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>((DraftSaveFrom) aLambdaS77S0210000_9.l0, awemeDraftLIZLLL, ((ImageEditingRootScene) aLambdaS77S0210000_9.l1).LLLIIL(), DraftVisibility.VISIBLE);
            final boolean z = aLambdaS77S0210000_9.z2;
            final ImageEditingRootScene imageEditingRootScene = (ImageEditingRootScene) aLambdaS77S0210000_9.l1;
            IDraftSaveCallback iDraftSaveCallback = new IDraftSaveCallback() { // from class: X.0RsI
                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveSuccess() {
                    String string;
                    if (z) {
                        Activity activity = imageEditingRootScene.getActivity();
                        if (activity != null) {
                            ImageEditingRootScene imageEditingRootScene2 = imageEditingRootScene;
                            AwemeDraft awemeDraft = awemeDraftLIZLLL;
                            C0S8H c0s8h = C0S8H.LIZ;
                            VideoPublishEditModel videoPublishEditModelLLLIIL = imageEditingRootScene2.LLLIIL();
                            Intrinsics.checkNotNull(awemeDraft);
                            C0S8C c0s8c = new C0S8C(activity, videoPublishEditModelLLLIIL, false, false, awemeDraft, null);
                            c0s8h.getClass();
                            C0S8H.LIZ(c0s8c);
                            ((EditPerfMobHelper) imageEditingRootScene2.f13843t.getValue()).LIZIZ("save_draft");
                            return;
                        }
                        return;
                    }
                    if (imageEditingRootScene.getActivity() == null) {
                        return;
                    }
                    Activity activity2 = imageEditingRootScene.getActivity();
                    Activity activity3 = imageEditingRootScene.getActivity();
                    if (activity3 != null) {
                        string = activity3.getString(R.string.__res_0x7f11658b);
                    } else {
                        string = null;
                    }
                    CreativeStyleToastFactory.LIZJ(activity2, string);
                }

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveFailed(String str) {
                    imageEditingRootScene.LLLIIL().setSaveTypeNormal();
                    CreativeStyleToastFactory.LIZJ(imageEditingRootScene.getApplicationContext(), C739390Ssg.LIZJ(R.string.__res_0x7f117745));
                }
            };
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld.LIZ.LJIJJLI(true, c426320Ggt, iDraftSaveCallback);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ImageEditingRootScene$quickSaveDraft$1$1((ImageEditingRootScene) aLambdaS77S0210000_9.l1, (DraftSaveFrom) aLambdaS77S0210000_9.l0, aLambdaS77S0210000_9.z2, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0210000_9(ImageEditingRootScene imageEditingRootScene, DraftSaveFrom draftSaveFrom, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageEditingRootScene;
        this.l0 = draftSaveFrom;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0210000_9(ComposerServiceImpl composerServiceImpl, boolean z, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = composerServiceImpl;
        this.z2 = z;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS77S0210000_9(IDraftDataWatcher.DraftDataCallback draftDataCallback, IDraftDataWatcher.DraftDataCallback draftDataCallback2, List<? extends AwemeDraft> list, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l1 = draftDataCallback;
        this.l0 = draftDataCallback2;
        this.z2 = list;
    }
}
