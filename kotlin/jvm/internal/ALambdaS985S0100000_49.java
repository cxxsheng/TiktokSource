package kotlin.jvm.internal;

import X.AbstractC2278081DzP;
import X.C1031910cqo;
import X.C1EGD;
import X.C1EGO;
import X.C1EGU;
import X.C1EHI;
import X.InterfaceC2152408Op;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.format.live.preview.interaction.FormatLiveSettingsUI;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.widget.CommonLoadingStatusView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.ui.PoiStreetFeedActivity;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.AiGeneralMarkdownStyleConfig;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.BaseMarkdownStyleConfig;
import com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrackEditView;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.commonmark.node.Node;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ALambdaS985S0100000_49 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(FormatLiveSettingsUI formatLiveSettingsUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = formatLiveSettingsUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(LiveRecordPreviewDialog liveRecordPreviewDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveRecordPreviewDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS985S0100000_49(AsyncBindManager asyncBindManager, AsyncBindManager<T> asyncBindManager2) {
        super(2);
        this.$t = asyncBindManager2;
        this.l0 = asyncBindManager;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(PoiStreetFeedActivity poiStreetFeedActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = poiStreetFeedActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(C1EGD c1egd, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1egd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(EditTextInputScene editTextInputScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editTextInputScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(BaseMarkdownStyleConfig baseMarkdownStyleConfig, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseMarkdownStyleConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(AbstractC2278081DzP abstractC2278081DzP, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC2278081DzP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(TrackEditView trackEditView, int i) {
        super(2);
        this.$t = i;
        this.l0 = trackEditView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(TrimEditPanelScene trimEditPanelScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = trimEditPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(AiGeneralMarkdownStyleConfig aiGeneralMarkdownStyleConfig, int i) {
        super(2);
        this.$t = i;
        this.l0 = aiGeneralMarkdownStyleConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS985S0100000_49(ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCVideoDoubleFeedDetailFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        return Integer.valueOf(((AiGeneralMarkdownStyleConfig) aLambdaS985S0100000_49.l0).LJIIJJI((Node) obj, (Node) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        return Integer.valueOf(((BaseMarkdownStyleConfig) aLambdaS985S0100000_49.l0).LJIIJJI((Node) obj, (Node) obj2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        ((Number) obj).intValue();
        TextStickerEditText.FillMode model = (TextStickerEditText.FillMode) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        ((C1EHI) ((EditTextInputScene) aLambdaS985S0100000_49.l0).getUiActions()).h.invoke(model);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((FormatLiveSettingsUI) aLambdaS985S0100000_49.l0).mobClickEvent("confirm_cancel");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        ((AsyncBindManager) aLambdaS985S0100000_49.l0).LJIILLIIL.LIZIZ(((Number) obj).intValue(), (Future) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber asyncSubscribe = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0).e.LLLLLLZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber asyncSubscribe = (IdentitySubscriber) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0).e.resetLoadMoreState();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!zBooleanValue) {
            AbstractC2278081DzP.LJIIL((AbstractC2278081DzP) aLambdaS985S0100000_49.l0, msg);
            AbstractC2278081DzP abstractC2278081DzP = (AbstractC2278081DzP) aLambdaS985S0100000_49.l0;
            abstractC2278081DzP.LJIJ(msg, abstractC2278081DzP.e, abstractC2278081DzP.LJII());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0).X3(), new ALambdaS933S0100000_49((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0, 211));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0).X3(), new ALambdaS933S0100000_49((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0, 212));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber asyncSubscribe = (IdentitySubscriber) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0)._$_findCachedViewById(R.id.y0f).setVisibility(0);
        ((DmtStatusView) ((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0)._$_findCachedViewById(R.id.y0f)).showError(true);
        ((DoubleBallSwipeRefreshLayout) ((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0)._$_findCachedViewById(R.id.vt7)).setRefreshing(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((C1EHI) ((EditTextInputScene) aLambdaS985S0100000_49.l0).getUiActions()).j.invoke(Integer.valueOf(((Number) obj2).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        String path = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(path, "path");
        if (zBooleanValue) {
            ((LiveRecordPreviewDialog) aLambdaS985S0100000_49.l0).publishVideo(2, path, true);
        } else {
            LiveRecordPreviewDialog liveRecordPreviewDialog = (LiveRecordPreviewDialog) aLambdaS985S0100000_49.l0;
            liveRecordPreviewDialog.publishVideo(2, liveRecordPreviewDialog.filePath, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            CommonLoadingStatusView commonLoadingStatusView = ((ECVideoDoubleFeedDetailFragment) aLambdaS985S0100000_49.l0).g;
            if (commonLoadingStatusView != null) {
                commonLoadingStatusView.LIZ();
            }
            CommonLoadingStatusView commonLoadingStatusView2 = ((ECVideoDoubleFeedDetailFragment) aLambdaS985S0100000_49.l0).g;
            if (commonLoadingStatusView2 != null) {
                commonLoadingStatusView2.setVisibility(0);
                commonLoadingStatusView2.setECStatus(2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (zBooleanValue) {
            CommonLoadingStatusView commonLoadingStatusView = ((ECVideoDoubleFeedDetailFragment) aLambdaS985S0100000_49.l0).g;
            if (commonLoadingStatusView != null) {
                commonLoadingStatusView.LIZ();
            }
            CommonLoadingStatusView commonLoadingStatusView2 = ((ECVideoDoubleFeedDetailFragment) aLambdaS985S0100000_49.l0).g;
            if (commonLoadingStatusView2 != null) {
                commonLoadingStatusView2.setVisibility(0);
                commonLoadingStatusView2.setECStatus(1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List doubleFeedCardList = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(doubleFeedCardList, "doubleFeedCardList");
        DoubleFeedAdapter doubleFeedAdapter = ((ECVideoDoubleFeedDetailFragment) aLambdaS985S0100000_49.l0).e;
        if (doubleFeedAdapter != null) {
            DiffableAdapter.DefaultImpls.submitList(doubleFeedAdapter, doubleFeedCardList);
        }
        DoubleFeedAdapter doubleFeedAdapter2 = ((ECVideoDoubleFeedDetailFragment) aLambdaS985S0100000_49.l0).e;
        if (doubleFeedAdapter2 != null) {
            doubleFeedAdapter2.getItemCount();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        IdentitySubscriber asyncSubscribe = (IdentitySubscriber) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        asyncSubscribe.withState(((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0).X3(), new ALambdaS933S0100000_49((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0, 209));
        ((DoubleBallSwipeRefreshLayout) ((PoiStreetFeedActivity) aLambdaS985S0100000_49.l0)._$_findCachedViewById(R.id.vt7)).setRefreshing(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        List<String> prefetchKeyList = (List) obj;
        Map<String, ? extends Object> response = (Map) obj2;
        Intrinsics.checkNotNullParameter(prefetchKeyList, "prefetchKeyList");
        Intrinsics.checkNotNullParameter(response, "response");
        C1EGD c1egd = (C1EGD) aLambdaS985S0100000_49.l0;
        if (c1egd.LJFF != null) {
            try {
                Logger.LJ("[state][block] updateGlobalProps", "PrefetchUpdateGlobalProps");
                JSONObject jSONObjectLIZ = C1031910cqo.LIZ(response);
                for (String str : prefetchKeyList) {
                    C1EGO c1ego = c1egd.LJIIL;
                    if (c1ego != null) {
                        c1ego.LJJLI(str);
                    }
                }
                C1EGU c1egu = c1egd.LJIIIZ;
                if (c1egu != null) {
                    c1egu.LJIIJ(response);
                }
                C1EGU c1egu2 = c1egd.LJIIIZ;
                if (c1egu2 != null) {
                    c1egu2.LJIILIIL(jSONObjectLIZ);
                }
                C1EGU c1egu3 = c1egd.LJIIIZ;
                if (c1egu3 != null) {
                    c1egu3.LJJIJIIJI();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ecb", "bipre3d", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.LIZIZ("[state][block] dispatch error", th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        int i = (int) fFloatValue;
        if (((TrackEditView) aLambdaS985S0100000_49.l0).d.getLayoutParams().width + i >= ((TrackEditView) aLambdaS985S0100000_49.l0).r) {
            float contentLength = r1.b.getContentLength() - fFloatValue;
            TrackEditView trackEditView = (TrackEditView) aLambdaS985S0100000_49.l0;
            if (contentLength >= trackEditView.s) {
                trackEditView.d.getLayoutParams().width += i;
                ((TrackEditView) aLambdaS985S0100000_49.l0).d.requestLayout();
                TrackEditView trackEditView2 = (TrackEditView) aLambdaS985S0100000_49.l0;
                int iLIZIZ = trackEditView2.LIZIZ(trackEditView2.d.getLayoutParams().width);
                InterfaceC2152408Op callBack = ((TrackEditView) aLambdaS985S0100000_49.l0).getCallBack();
                if (callBack != null) {
                    callBack.LIZIZ(iLIZIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS985S0100000_49 aLambdaS985S0100000_49, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        int i = (int) fFloatValue;
        if (((TrackEditView) aLambdaS985S0100000_49.l0).e.getLayoutParams().width - i >= ((TrackEditView) aLambdaS985S0100000_49.l0).r) {
            float contentLength = r1.b.getContentLength() + fFloatValue;
            TrackEditView trackEditView = (TrackEditView) aLambdaS985S0100000_49.l0;
            if (contentLength >= trackEditView.s) {
                trackEditView.e.getLayoutParams().width -= i;
                ((TrackEditView) aLambdaS985S0100000_49.l0).e.requestLayout();
                TrackEditView trackEditView2 = (TrackEditView) aLambdaS985S0100000_49.l0;
                int iLIZIZ = trackEditView2.LIZIZ(trackEditView2.e.getLayoutParams().width);
                TrackEditView trackEditView3 = (TrackEditView) aLambdaS985S0100000_49.l0;
                int i2 = trackEditView3.o - iLIZIZ;
                InterfaceC2152408Op callBack = trackEditView3.getCallBack();
                if (callBack != null) {
                    callBack.LIZIZ(i2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS985S0100000_49 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS985S0100000_49.invoke$19(kotlin.jvm.internal.ALambdaS985S0100000_49, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
