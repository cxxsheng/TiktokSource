package kotlin.jvm.internal;

import X.C407850FsC;
import X.C419500GQf;
import X.C419590GQo;
import X.C419720GRb;
import X.C536670KuU;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.favorites.ui.CollectPrivacyStatusManageViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumSelectSize;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.EditorHelperStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.toolbar.optimize.config.MicrophoneConfig;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbnailMobUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS114S0101000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(int i, MvChoosePhotoScene mvChoosePhotoScene, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = mvChoosePhotoScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(int i, CreationData creationData, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(C419720GRb c419720GRb, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c419720GRb;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(Creation creation, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = creation;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0101000_9(List list, List<AIAutoPromptInfo> list2, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
        this.i1 = list2;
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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        String shootWay;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "album_panel");
        creativeMobEvent.appendParam("draft_cnt", aLambdaS114S0101000_9.i1);
        ShortVideoContext shortVideoContext = ((MvChoosePhotoScene) aLambdaS114S0101000_9.l0).shortVideoContext;
        if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (shootWay = editReportModel.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        String prompt;
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        EditorHelperStatus editorHelperStatus = EditorHelperStatus.CHANGE;
        AIAutoPromptInfo aIAutoPromptInfo = (AIAutoPromptInfo) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS114S0101000_9.l0, aLambdaS114S0101000_9.i1);
        if (aIAutoPromptInfo == null || (prompt = aIAutoPromptInfo.getPrompt()) == null) {
            prompt = "";
        }
        return C419500GQf.LIZ(setState, null, new C419590GQo(prompt, true), null, null, null, editorHelperStatus, null, null, false, false, null, null, null, false, 16349);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C419720GRb) aLambdaS114S0101000_9.l0).a.Zk1(aLambdaS114S0101000_9.i1, true)) {
            ((C419720GRb) aLambdaS114S0101000_9.l0).notifyItemChanged(aLambdaS114S0101000_9.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InfiniThumbnailMobUtils.LIZ((CreationData) aLambdaS114S0101000_9.l0, creativeMobEvent);
        creativeMobEvent.appendParam("is_click_add", aLambdaS114S0101000_9.i1);
        if (CreationReviewerExtKt.LLLLZLLIL((CreationData) aLambdaS114S0101000_9.l0)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_note", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        ((LiveData) ((CollectPrivacyStatusManageViewModel) aLambdaS114S0101000_9.l0).g.getValue()).setValue(new C407850FsC(CollectionsKt__CollectionsKt.emptyList(), aLambdaS114S0101000_9.i1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request set settings err on CollectPrivacyStatusManageViewModel key=open_collect_detail_v2 err=");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        ((CollectPrivacyStatusManageViewModel) aLambdaS114S0101000_9.l0).i = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder ");
        sb.append(aLambdaS114S0101000_9.i1);
        sb.append(" error,holder= ");
        sb.append((RecyclerView.ViewHolder) aLambdaS114S0101000_9.l0);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        Creation creation2 = (Creation) aLambdaS114S0101000_9.l0;
        if (creation2 != null) {
            creation.copyFrom(creation2);
        }
        creation.setBizData(CreationDslKt.bizData(new ALambdaS24S0001000_9(aLambdaS114S0101000_9.i1, 0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        String shootWay;
        String enterFrom;
        int i;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS114S0101000_9.l0;
        String str = null;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS114S0101000_9.l0;
        if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        ShortVideoContext shortVideoContext3 = (ShortVideoContext) aLambdaS114S0101000_9.l0;
        if (shortVideoContext3 != null) {
            str = shortVideoContext3.F;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("content_source", "upload");
        creativeMobEvent.appendParam("content_type", "multi_photo");
        int i2 = 0;
        if (aLambdaS114S0101000_9.i1 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        if (aLambdaS114S0101000_9.i1 + 1 > 1) {
            i2 = 1;
        }
        creativeMobEvent.appendParam("pre_multi_content", i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("draft_id", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ((VideoPublishEditModel) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("is_edited", aLambdaS114S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ((VideoPublishEditModel) aLambdaS114S0101000_9.l0);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS114S0101000_9.l0));
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("title_cnt_char", aLambdaS114S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_TICK);
        album.setHintText(((C536670KuU) aLambdaS114S0101000_9.l0).LIZ().getString(R.string.__res_0x7f118980, 1));
        album.setMinSelectSize(new AlbumSelectSize(250, 250, ((C536670KuU) aLambdaS114S0101000_9.l0).LIZ().getString(R.string.__res_0x7f1189bd)));
        album.setRequestCode(aLambdaS114S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS114S0101000_9((C536670KuU) aLambdaS114S0101000_9.l0, aLambdaS114S0101000_9.i1, 14)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((C536670KuU) aLambdaS114S0101000_9.l0, 685)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(796)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS413S0000000_53.get$arr$(337)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((MicrophoneConfig) aLambdaS114S0101000_9.l0).LJJJJLL().F);
        creativeMobEvent.appendParam("shoot_way", ((MicrophoneConfig) aLambdaS114S0101000_9.l0).LJJJJLL().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((MicrophoneConfig) aLambdaS114S0101000_9.l0).LJJJJLL().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("to_status", aLambdaS114S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("quality_value", aLambdaS114S0101000_9.i1);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS114S0101000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("is_multi_content", CreationReviewerExtKt.LJJLIIIJJIZ((CreationData) aLambdaS114S0101000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("quality_value", aLambdaS114S0101000_9.i1);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS114S0101000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("is_multi_content", CreationReviewerExtKt.LJJLIIIJJIZ((CreationData) aLambdaS114S0101000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        String aiEntrance;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AvAlbumModel avAlbumModel = ((AIGCPortraitTopBannerView) aLambdaS114S0101000_9.l0).k;
        AvAlbumModel avAlbumModel2 = null;
        if (avAlbumModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
            avAlbumModel = null;
        }
        creativeMobEvent.appendParam("enter_from", avAlbumModel.d);
        AvAlbumModel avAlbumModel3 = ((AIGCPortraitTopBannerView) aLambdaS114S0101000_9.l0).k;
        if (avAlbumModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
            avAlbumModel3 = null;
        }
        AICreationModel aICreationModel = avAlbumModel3.R4;
        if (aICreationModel != null) {
            aiEntrance = aICreationModel.getAiEntrance();
        } else {
            aiEntrance = null;
        }
        creativeMobEvent.appendParam("ai_entrance", aiEntrance);
        AvAlbumModel avAlbumModel4 = ((AIGCPortraitTopBannerView) aLambdaS114S0101000_9.l0).k;
        if (avAlbumModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avAlbumModel");
        } else {
            avAlbumModel2 = avAlbumModel4;
        }
        creativeMobEvent.appendParam("shoot_way", avAlbumModel2.c);
        creativeMobEvent.appendParam("ai_role_status", aLambdaS114S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("quality_value", aLambdaS114S0101000_9.i1);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS114S0101000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("is_multi_content", CreationReviewerExtKt.LJJLIIIJJIZ((CreationData) aLambdaS114S0101000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS114S0101000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("is_multi_content", 1);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("is_sync_finish", aLambdaS114S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ((VideoPublishEditModel) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII((VideoPublishEditModel) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ((VideoPublishEditModel) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("shoot_mode", ((VideoPublishEditModel) aLambdaS114S0101000_9.l0).getEditContextModel().getShootMode());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS114S0101000_9.i1);
        creativeMobEvent.appendParam("is_nle", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_TICK);
        album.setColumnCount(3);
        album.setHintText(((ChangeCoverPresenter) aLambdaS114S0101000_9.l0).LIZIZ().getString(R.string.__res_0x7f116d7d, 1));
        album.setMinSelectSize(new AlbumSelectSize(250, 250, ((ChangeCoverPresenter) aLambdaS114S0101000_9.l0).LIZIZ().getString(R.string.__res_0x7f116727)));
        album.setRequestCode(aLambdaS114S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS114S0101000_9((ChangeCoverPresenter) aLambdaS114S0101000_9.l0, aLambdaS114S0101000_9.i1, 8)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((ChangeCoverPresenter) aLambdaS114S0101000_9.l0, 283)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(425)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS413S0000000_53.get$arr$(309)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        creativeMobEvent.appendParam("creation_id", ((MicrophoneConfig) aLambdaS114S0101000_9.l0).LJJJJLL().F);
        creativeMobEvent.appendParam("to_status", "on");
        creativeMobEvent.appendParam("shoot_way", ((MicrophoneConfig) aLambdaS114S0101000_9.l0).LJJJJLL().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((MicrophoneConfig) aLambdaS114S0101000_9.l0).LJJJJLL().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        if (((MicrophoneConfig) aLambdaS114S0101000_9.l0).LJJJJLL().u1) {
            str = "click_draft";
        } else {
            str = "";
        }
        creativeMobEvent.appendParam("enter_method", str);
        creativeMobEvent.appendParam("music_id", ((MicrophoneConfig) aLambdaS114S0101000_9.l0).LJJJJLL().d);
        creativeMobEvent.appendParam("mic_permission ", aLambdaS114S0101000_9.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS114S0101000_9 aLambdaS114S0101000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS114S0101000_9.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("tab_name", CreationReviewerExtKt.LJLJJL((CreationData) aLambdaS114S0101000_9.l0));
        creativeMobEvent.appendParam("shoot_mode", ((CreationData) aLambdaS114S0101000_9.l0).getEditContextModel().getShootMode());
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS114S0101000_9.l0).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS114S0101000_9.i1);
        creativeMobEvent.appendParam("is_nle", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(VideoPublishEditModel videoPublishEditModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = videoPublishEditModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(AIGCPortraitTopBannerView aIGCPortraitTopBannerView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = aIGCPortraitTopBannerView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(MicrophoneConfig microphoneConfig, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = microphoneConfig;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(ChangeCoverPresenter changeCoverPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = changeCoverPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(CollectPrivacyStatusManageViewModel collectPrivacyStatusManageViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = collectPrivacyStatusManageViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(CreationData creationData, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = creationData;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(ShortVideoContext shortVideoContext, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = shortVideoContext;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0101000_9(C536670KuU c536670KuU, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c536670KuU;
        this.i1 = i;
    }
}
