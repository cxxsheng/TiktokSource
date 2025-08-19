package com.ss.android.ugc.aweme.shortvideo.ui.update;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C017S;
import X.C0MDO;
import X.C0T54;
import X.C0TEI;
import X.C0TES;
import X.C0TH8;
import X.C0TH9;
import X.C0THC;
import X.C0THG;
import X.C0TJP;
import X.C16YZ;
import X.C427870GjO;
import X.C5630021h;
import X.C722060SDx;
import X.C749750TMk;
import X.C750700TQb;
import X.C757600Tgx;
import X.C758380TiD;
import X.C758650Tie;
import X.C759230Tja;
import X.C759290Tjg;
import X.C769960U2d;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.download.DownloadImageManager;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.extension.PublishExtensionManager;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewFeedComponentsStyleExperiment;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishPreviewPageAnimationExperiment;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVMentionEditText;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtensionKt;
import com.ss.android.ugc.aweme.services.publish.MobParam;
import com.ss.android.ugc.aweme.services.publish.PublishComposerBizData;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cocreate.CoCreateModuleNew;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractStickerTracksContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.expand.ExpandModule;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentReeditSettingItem;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImageThumbnailContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ChooseCoverActivity;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class EditAwemePublishFragment extends Fragment implements CoroutineScope, SceneInterface {
    public final PublishSubject<Integer> A;
    public DmtTextView B;
    public DmtTextView C;
    public DmtTextView D;
    public boolean E;
    public boolean F;
    public final Lazy G;
    public final C0TH8 H;
    public final C0TH9 I;

    /* renamed from: J, reason: collision with root package name */
    public final C0THG f12627J;
    public VideoPublishEditModel d;
    public EditAwemeModel e;
    public HashTagMentionEditText g;
    public SimpleDraweeView h;
    public PermissionSettingItem j;
    public CommonItemView k;
    public EditAwemeLinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ImageThumbnailContainer f12628m;
    public PaymentReeditSettingItem n;
    public TitleModule o;
    public C759230Tja p;
    public C759290Tjg q;
    public C769960U2d r;
    public C0THC s;

    /* renamed from: t, reason: collision with root package name */
    public CoCreateModuleNew f12629t;
    public ExpandModule u;
    public ExtensionDataRepo y;
    public final CoroutineContext c = C0MDO.LIZ.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
    public final ArrayList<String> f = new ArrayList<>();
    public final PublishExtensionManager v = new PublishExtensionManager(AVPublishContentType.EditAweme, null);
    public final C758650Tie w = new C758650Tie();
    public final DownloadImageManager x = new DownloadImageManager();
    public final CompositeDisposable z = new CompositeDisposable();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/ui/update/EditAwemePublishFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EditAwemePublishFragment";
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:392:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0b32  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0b54  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0ba1  */
    /* JADX WARN: Type inference failed for: r10v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v61, types: [T, java.lang.String] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r33, android.os.Bundle r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        JobKt__JobKt.cancel$default(this.c, (CancellationException) null, 1, (Object) null);
        this.z.dispose();
    }

    public final void AV() {
        ExpandModule expandModule = this.u;
        if (expandModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandModule");
            expandModule = null;
        }
        expandModule.LJFF();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void BV() {
        PublishComposer publish;
        VideoPublishEditModel videoPublishEditModel = this.d;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        Creation creation = videoPublishEditModel.getCreation();
        if (creation != null && (publish = creation.getPublish()) != null) {
            VideoPublishEditModel videoPublishEditModel3 = this.d;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
            } else {
                videoPublishEditModel2 = videoPublishEditModel3;
            }
            ComposerExt.LIZIZ(publish, videoPublishEditModel2, new ALambdaS594S0200000_18(creation, this, 4));
        }
    }

    public final void HV() {
        C759290Tjg c759290Tjg;
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0THR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExpandModule expandModule = this.a.u;
                    if (expandModule == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("expandModule");
                        expandModule = null;
                    }
                    expandModule.LJIILJJIL(false);
                }
            });
        }
        if (PublishVideoTitleExperiment.INSTANCE.isOpen()) {
            VideoPublishEditModel videoPublishEditModel = this.d;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            if (C0T54.LJ(C722060SDx.LIZ(videoPublishEditModel)) && (c759290Tjg = this.q) != null) {
                c759290Tjg.LJ(false);
            }
        }
    }

    public final void JV() {
        VideoPublishEditModel videoPublishEditModel = this.d;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        if (C749750TMk.LJI(videoPublishEditModel)) {
            if (this.F) {
                wV();
            }
            if (this.E) {
                xV();
                return;
            }
            return;
        }
        C758650Tie c758650Tie = this.w;
        if (c758650Tie.LJ) {
            return;
        }
        c758650Tie.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0TH8] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0TH9] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0THG] */
    public EditAwemePublishFragment() {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.A = publishSubjectCreate;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 297));
        this.H = new IPublishService.IPublishDataContainer() { // from class: X.0TH8
            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final int ZF() {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final /* synthetic */ String getCoverImagePath() {
                return IPublishService.IPublishDataContainer.CC.$default$getCoverImagePath(this);
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final /* synthetic */ int getPublishType() {
                return IPublishService.IPublishDataContainer.CC.$default$getPublishType(this);
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final /* synthetic */ List getTitleTags() {
                return IPublishService.IPublishDataContainer.CC.$default$getTitleTags(this);
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final /* synthetic */ String getVideoPath() {
                return IPublishService.IPublishDataContainer.CC.$default$getVideoPath(this);
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final boolean hJ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final double[] mg(String str) {
                return new double[2];
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final /* synthetic */ void updateTitle(String str) {
                IPublishService.IPublishDataContainer.CC.$default$updateTitle(this, str);
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final void xT() {
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final List<String> getFilePaths() {
                return new ArrayList();
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final List<Triple<String, String, String>> getImageInfo() {
                return new ArrayList();
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final String getEmbeddingUri() {
                MutableLiveData<String> embeddingUri;
                String value;
                ExtensionDataRepo extensionDataRepo = this.a.y;
                if (extensionDataRepo == null || (embeddingUri = extensionDataRepo.getEmbeddingUri()) == null || (value = embeddingUri.getValue()) == null) {
                    return "";
                }
                return value;
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final String getPublishTitleString() {
                TitleModule titleModule = this.a.o;
                if (titleModule == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleModule");
                    titleModule = null;
                }
                String strLJI = titleModule.LJI();
                Intrinsics.checkNotNullExpressionValue(strLJI, "getTextAsString(...)");
                return strLJI;
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final String getRecommendTagString() {
                String strLIZ;
                C769960U2d c769960U2d = this.a.r;
                if (c769960U2d == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
                    c769960U2d = null;
                }
                FakeHorizontalHashTagListModule fakeHorizontalHashTagListModule = c769960U2d.f2316t;
                if (fakeHorizontalHashTagListModule != null) {
                    strLIZ = fakeHorizontalHashTagListModule.LIZ();
                } else {
                    strLIZ = "";
                }
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getHashTagListString(...)");
                return strLIZ;
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final String getTitleTagString() {
                TitleModule titleModule = this.a.o;
                if (titleModule == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleModule");
                    titleModule = null;
                }
                String strLJ = titleModule.LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ, "getAllHashTagNameAsString(...)");
                return strLJ;
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final String getZipUri() {
                MutableLiveData<String> zipUrl;
                String value;
                ExtensionDataRepo extensionDataRepo = this.a.y;
                if (extensionDataRepo == null || (zipUrl = extensionDataRepo.getZipUrl()) == null || (value = zipUrl.getValue()) == null) {
                    return "";
                }
                return value;
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final int getItemType() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                if (C0T54.LJ(C722060SDx.LIZ(videoPublishEditModel))) {
                    return ICommonFeedService.ItemTypeForAnchor.VIDEO.getRpcValue();
                }
                return ICommonFeedService.ItemTypeForAnchor.IMAGE.getRpcValue();
            }

            @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
            public final void addTopicToPublish(List<TopicData> list) {
                if (list == null) {
                    return;
                }
                for (TopicData topicData : list) {
                    if (HashTagCountLimitLevelExperiment.LIZJ()) {
                        return;
                    }
                    String name = topicData.getName();
                    TitleModule titleModule = this.a.o;
                    TitleModule titleModule2 = null;
                    if (titleModule == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleModule");
                        titleModule = null;
                    }
                    String strValueOf = String.valueOf(titleModule.LIZIZ.getText());
                    TitleModule titleModule3 = this.a.o;
                    if (titleModule3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleModule");
                        titleModule3 = null;
                    }
                    if (!C0TYL.LIZIZ(name, strValueOf, titleModule3.LIZIZ.getExternalHashTagList())) {
                        TitleModule titleModule4 = this.a.o;
                        if (titleModule4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("titleModule");
                        } else {
                            titleModule2 = titleModule4;
                        }
                        AVChallenge aVChallenge = new AVChallenge();
                        aVChallenge.challengeName = topicData.getName();
                        titleModule2.LIZIZ(aVChallenge);
                    }
                }
            }
        };
        this.I = new C16YZ() { // from class: X.0TH9
            @Override // X.C16YZ
            public final /* bridge */ /* synthetic */ Triple getPublishCover() {
                return null;
            }

            @Override // X.C16YZ
            public final String getTitleText() {
                return "";
            }

            @Override // X.C16YZ
            public final String yI() {
                return "";
            }

            @Override // X.C16YZ
            public final List<List<String>> Qp() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C16YZ
            public final void GK() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                videoPublishEditModel.microAppModel = null;
            }

            @Override // X.C16YZ
            public final String getContributionHotSpot() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                return videoPublishEditModel.contributionHotSpot;
            }

            @Override // X.C16YZ
            public final BaseShortVideoContext sE() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    return null;
                }
                return videoPublishEditModel;
            }

            @Override // X.C16YZ
            public final void Eq() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                videoPublishEditModel.getEditReportModel().setNonCommerceAnchor(null);
            }

            @Override // X.C16YZ
            public final CommerceModel getCommerceModel() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                return videoPublishEditModel.getCommerceModel();
            }

            @Override // X.C16YZ
            public final String getContentText() {
                TitleModule titleModule = this.a.o;
                if (titleModule == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleModule");
                    titleModule = null;
                }
                return titleModule.LJI();
            }

            @Override // X.C16YZ
            public final VideoBindMaterial getVideoBindMaterial() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                HashTagMentionEditText hashTagMentionEditText = null;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                HashTagMentionEditText hashTagMentionEditText2 = this.a.g;
                if (hashTagMentionEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mentionEditText");
                } else {
                    hashTagMentionEditText = hashTagMentionEditText2;
                }
                return C0TSP.LIZIZ(videoPublishEditModel, hashTagMentionEditText);
            }

            @Override // X.C16YZ
            public final String xb() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                return C718420Rzx.LIZ(videoPublishEditModel);
            }

            @Override // X.C16YZ
            public final boolean yB() {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                VideoPublishEditModel videoPublishEditModel2 = null;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                if (TextUtils.isEmpty(videoPublishEditModel.microAppId)) {
                    VideoPublishEditModel videoPublishEditModel3 = this.a.d;
                    if (videoPublishEditModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel3 = null;
                    }
                    if (videoPublishEditModel3.microAppModel == null) {
                        return false;
                    }
                }
                VideoPublishEditModel videoPublishEditModel4 = this.a.d;
                if (videoPublishEditModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                } else {
                    videoPublishEditModel2 = videoPublishEditModel4;
                }
                if (videoPublishEditModel2.poiIndirect == null) {
                    return true;
                }
                return false;
            }

            @Override // X.C16YZ
            public final List<PoiStruct> Ne() {
                ExtensionDataRepo extensionDataRepo;
                AnchorUpdater updateAnchor;
                VideoPublishEditModel videoPublishEditModel = null;
                if (this.a.getActivity() != null && (extensionDataRepo = this.a.y) != null && (updateAnchor = extensionDataRepo.getUpdateAnchor()) != null && updateAnchor.getValue() != null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                VideoPublishEditModel videoPublishEditModel2 = this.a.d;
                if (videoPublishEditModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                } else {
                    videoPublishEditModel = videoPublishEditModel2;
                }
                InteractStickerTracksContext interactStickerTracksContextLJIIL = C0TMS.LJIIL(videoPublishEditModel.getMainBusinessContext());
                if (interactStickerTracksContextLJIIL == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                List<InteractStickerStruct> stickerStructsByPage = interactStickerTracksContextLJIIL.getStickerStructsByPage(InteractTrackPage.TRACK_PAGE_EDIT);
                ArrayList arrayList = new ArrayList();
                for (InteractStickerStruct interactStickerStruct : stickerStructsByPage) {
                    PoiStruct poiStruct = new PoiStruct();
                    if (interactStickerStruct.getPoiStruct() != null) {
                        poiStruct = interactStickerStruct.getPoiStruct();
                        Intrinsics.checkNotNull(poiStruct);
                    }
                    if (!TextUtils.isEmpty(poiStruct.poiId) && !TextUtils.isEmpty(poiStruct.poiName)) {
                        arrayList.add(poiStruct);
                    }
                    if (arrayList.size() == 3) {
                        break;
                    }
                }
                return arrayList;
            }

            @Override // X.C16YZ
            public final void setCommerceModel(CommerceModel commerceModel) {
                VideoPublishEditModel videoPublishEditModel = this.a.d;
                if (videoPublishEditModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel = null;
                }
                videoPublishEditModel.setCommerceModel(commerceModel);
            }
        };
        this.f12627J = new AVPublishExtensionComponent() { // from class: X.0THG
            @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
            public final void mobPoiLoadEnd() {
            }

            @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
            public final void mobPoiLoadStart() {
            }

            @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
            public final C16YZ dataContainer() {
                return this.a.I;
            }

            @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
            public final Context getComponentContext() {
                return this.a.getActivity();
            }

            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                Lifecycle lifecycle = this.a.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                return lifecycle;
            }

            @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
            public final IAVMentionEditText mentionEditText() {
                HashTagMentionEditText hashTagMentionEditText = this.a.g;
                if (hashTagMentionEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mentionEditText");
                    return null;
                }
                return hashTagMentionEditText;
            }
        };
    }

    public final void uV() {
        if (HashTagCountLimitLevelExperiment.LIZIZ()) {
            Context context = getContext();
            VideoPublishEditModel videoPublishEditModel = this.d;
            VideoPublishEditModel videoPublishEditModel2 = null;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            EditReportModel editReportModel = videoPublishEditModel.getEditReportModel();
            VideoPublishEditModel videoPublishEditModel3 = this.d;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
            } else {
                videoPublishEditModel2 = videoPublishEditModel3;
            }
            HashTagCountLimitLevelExperiment.LJFF(context, editReportModel, videoPublishEditModel2.getEditContextModel().getCreationId());
            return;
        }
        zV();
        CreativeMonitorExperiment.LJII("click_confirm_fix_button", new ALambdaS893S0100000_9(this, 576));
        vV();
    }

    public final void wV() {
        this.F = false;
        VideoPublishEditModel videoPublishEditModel = this.d;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        VideoPublishEditModel videoPublishEditModel3 = this.d;
        if (videoPublishEditModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel3 = null;
        }
        PublishMobHelper.LJI(videoPublishEditModel, videoPublishEditModel3.getEditReportModel().getEnterFrom(), "click_cover", true, null);
        C758380TiD c758380TiD = C758380TiD.LIZ;
        VideoPublishEditModel videoPublishEditModel4 = this.d;
        if (videoPublishEditModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel4 = null;
        }
        if (C758380TiD.LIZ(videoPublishEditModel4)) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            VideoPublishEditModel videoPublishEditModel5 = this.d;
            if (videoPublishEditModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
            } else {
                videoPublishEditModel2 = videoPublishEditModel5;
            }
            c758380TiD.LIZIZ(videoPublishEditModel2, activity, 3, "twice_publish");
            return;
        }
        FragmentActivity activity2 = getActivity();
        VideoPublishEditModel videoPublishEditModel6 = this.d;
        if (videoPublishEditModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoPublishEditModel2 = videoPublishEditModel6;
        }
        ChooseCoverActivity.Y3(activity2, videoPublishEditModel2, "video_edit_aweme", 1);
    }

    public final void xV() {
        String strLJI;
        this.E = false;
        VideoPublishEditModel videoPublishEditModel = this.d;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        VideoPublishEditModel videoPublishEditModel3 = this.d;
        if (videoPublishEditModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel3 = null;
        }
        PublishMobHelper.LJIIIZ(videoPublishEditModel, 0, videoPublishEditModel3.getEditReportModel().getEnterFrom());
        FragmentActivity activity = getActivity();
        SimpleDraweeView simpleDraweeView = this.h;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            simpleDraweeView = null;
        }
        DmtTextView dmtTextView = this.B;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCoverLayer");
            dmtTextView = null;
        }
        VideoPublishEditModel videoPublishEditModel4 = this.d;
        if (videoPublishEditModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel4 = null;
        }
        Lazy lazy = PublishPreviewFeedComponentsStyleExperiment.LIZ;
        VideoPublishEditModel videoPublishEditModel5 = this.d;
        if (videoPublishEditModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel5 = null;
        }
        videoPublishEditModel5.isImageEditMode();
        if (PublishPreviewFeedComponentsStyleExperiment.LIZ()) {
            TitleModule titleModule = this.o;
            if (titleModule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleModule");
                titleModule = null;
            }
            strLJI = titleModule.LJI();
        } else {
            strLJI = null;
        }
        VideoPublishEditModel videoPublishEditModel6 = this.d;
        if (videoPublishEditModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoPublishEditModel2 = videoPublishEditModel6;
        }
        videoPublishEditModel2.isImageEditMode();
        VEVideoPublishPreviewActivity.a4(activity, 8, simpleDraweeView, dmtTextView, videoPublishEditModel4, strLJI, PublishPreviewPageAnimationExperiment.LIZ());
    }

    public final void vV() {
        List<TextExtraStruct> textExtra;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            VideoPublishEditModel videoPublishEditModel = this.d;
            EditAwemeModel editAwemeModel = null;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            PublishModel publishModel = videoPublishEditModel.getPublishModel();
            VideoPublishEditModel videoPublishEditModel2 = this.d;
            if (videoPublishEditModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel2 = null;
            }
            publishModel.setText(C5630021h.LIZ(videoPublishEditModel2.getPublishModel().getText()));
            Pattern pattern = C0TJP.LIZ;
            VideoPublishEditModel model = this.d;
            if (model == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                model = null;
            }
            Intrinsics.checkNotNullParameter(model, "model");
            if (model.isImageEditMode()) {
                ALog.d("IndependentCaption", "<recalCaptionAndExtra>");
                Pair pairLJFF = C0TJP.LJFF(model);
                model.getPublishModel().setTitle(null);
                PublishModel publishModel2 = model.getPublishModel();
                String text = (String) pairLJFF.getFirst();
                if (text == null) {
                    text = model.getPublishModel().getText();
                }
                publishModel2.setText(text);
                PublishModel publishModel3 = model.getPublishModel();
                List list = (List) pairLJFF.getSecond();
                if (list == null || (textExtra = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                    textExtra = model.getPublishModel().getTextExtra();
                }
                publishModel3.setTextExtra(textExtra);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<recalCaptionAndExtra>    text = <");
                sb.append(model.getPublishModel().getText());
                sb.append('>');
                ALog.d("IndependentCaption", StringBuilderCache.release(sb));
            }
            VideoPublishEditModel videoPublishEditModel3 = this.d;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel3 = null;
            }
            Intrinsics.checkNotNull(videoPublishEditModel3, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_video_publish_args", (Parcelable) videoPublishEditModel3);
            EditAwemeModel editAwemeModel2 = this.e;
            if (editAwemeModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
            } else {
                editAwemeModel = editAwemeModel2;
            }
            intent.putExtra("extra_video_edit_aweme_model", editAwemeModel);
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zV() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r4 = r6.d
            java.lang.String r5 = "mModel"
            r3 = 0
            if (r4 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r4 = r3
        Lb:
            com.ss.android.ugc.aweme.shortvideo.TitleModule r0 = r6.o
            java.lang.String r2 = "titleModule"
            if (r0 != 0) goto L15
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L15:
            r0.LJIJ()
            com.ss.ugc.aweme.creative.PublishModel r1 = r4.getPublishModel()
            com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment r0 = com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment.INSTANCE
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r6.d
            if (r0 != 0) goto L2c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r3
        L2c:
            boolean r0 = r0.isImageEditMode()
            if (r0 != 0) goto L7a
            X.0Tjg r0 = r6.q
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.LIZJ()
        L3a:
            r1.setTitle(r0)
            com.ss.ugc.aweme.creative.PublishModel r1 = r4.getPublishModel()
            com.ss.android.ugc.aweme.shortvideo.TitleModule r0 = r6.o
            if (r0 != 0) goto L49
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L49:
            java.lang.String r0 = r0.LJI()
            r1.setText(r0)
            com.ss.ugc.aweme.creative.PublishModel r1 = r4.getPublishModel()
            com.ss.android.ugc.aweme.shortvideo.TitleModule r0 = r6.o
            if (r0 != 0) goto L78
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L5b:
            java.util.List r0 = r3.LJFF()
            if (r0 != 0) goto L66
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L66:
            r1.setTextExtra(r0)
            com.ss.android.ugc.aweme.extension.PublishExtensionManager r3 = r6.v
            java.lang.Class<com.ss.android.ugc.aweme.services.publish.PoiPublishModel> r2 = com.ss.android.ugc.aweme.services.publish.PoiPublishModel.class
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 382(0x17e, float:5.35E-43)
            r1.<init>(r6, r0)
            r3.LJIIIIZZ(r2, r1)
            return
        L78:
            r3 = r0
            goto L5b
        L7a:
            X.0Tja r0 = r6.p
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.LIZ()
            goto L3a
        L83:
            r0 = r3
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment.zV():void");
    }

    public final void IV(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = getView();
        ExpandModule expandModule = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.djj)) != null) {
            if (z) {
                C0TEI.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
            } else {
                C0TEI.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
            }
            float fLIZLLL = C0TEI.LIZLLL(z) + UIUtils.dip2Px(getContext(), 16.0f);
            ExpandModule expandModule2 = this.u;
            if (expandModule2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expandModule");
                expandModule2 = null;
            }
            int i = (int) fLIZLLL;
            ViewGroup.LayoutParams layoutParams = expandModule2.r.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.rightMargin = i;
            }
            int iLIZJ = C0TEI.LIZJ(z);
            ExpandModule expandModule3 = this.u;
            if (expandModule3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expandModule");
            } else {
                expandModule = expandModule3;
            }
            expandModule.LJIILL(iLIZJ);
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.djn)) != null) {
                if (z) {
                    C0TEI.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, false);
                } else {
                    C0TEI.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, false);
                }
            }
        }
    }

    public final void EV(Bundle bundle) {
        PublishComposerBizData publishComposerBizData;
        Anchor anchor;
        EditAwemeLinearLayout editAwemeLinearLayout = this.l;
        if (editAwemeLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionLayout");
            editAwemeLinearLayout = null;
        }
        editAwemeLinearLayout.setVisibility(0);
        if (getActivity() != null) {
            this.y = (ExtensionDataRepo) ViewModelProviders.of(this).get(ExtensionDataRepo.class);
        }
        ExtensionDataRepo extensionDataRepo = this.y;
        if (extensionDataRepo == null) {
            return;
        }
        MutableLiveData<Boolean> anchorForceDisable = extensionDataRepo.getAnchorForceDisable();
        Boolean bool = Boolean.TRUE;
        anchorForceDisable.setValue(bool);
        MutableLiveData<Boolean> anchorState = extensionDataRepo.getAnchorState();
        Boolean bool2 = Boolean.FALSE;
        anchorState.setValue(bool2);
        PublishExtensionManager publishExtensionManager = this.v;
        C0THG c0thg = this.f12627J;
        EditAwemeLinearLayout editAwemeLinearLayout2 = this.l;
        if (editAwemeLinearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionLayout");
            editAwemeLinearLayout2 = null;
        }
        VideoPublishEditModel videoPublishEditModel = this.d;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        PublishOutput publishOutputLIZ = C0TES.LIZ(videoPublishEditModel);
        VideoPublishEditModel videoPublishEditModel2 = this.d;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel2 = null;
        }
        String str = videoPublishEditModel2.poiData;
        VideoPublishEditModel videoPublishEditModel3 = this.d;
        if (videoPublishEditModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel3 = null;
        }
        DefaultSelectStickerPoi defaultSelectStickerPoi = videoPublishEditModel3.defaultSelectStickerPoi;
        VideoPublishEditModel videoPublishEditModel4 = this.d;
        if (videoPublishEditModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel4 = null;
        }
        POIModel pOIModel = videoPublishEditModel4.getPOIModel();
        VideoPublishEditModel videoPublishEditModel5 = this.d;
        if (videoPublishEditModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel5 = null;
        }
        MicroAppModel microAppModel = videoPublishEditModel5.microAppModel;
        C0TH9 c0th9 = this.I;
        VideoPublishEditModel videoPublishEditModel6 = this.d;
        if (videoPublishEditModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel6 = null;
        }
        String shootWay = videoPublishEditModel6.getEditReportModel().getShootWay();
        VideoPublishEditModel videoPublishEditModel7 = this.d;
        if (videoPublishEditModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel7 = null;
        }
        String creationId = videoPublishEditModel7.getEditContextModel().getCreationId();
        VideoPublishEditModel videoPublishEditModel8 = this.d;
        if (videoPublishEditModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel8 = null;
        }
        String strLJIJJ = VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel8);
        VideoPublishEditModel videoPublishEditModel9 = this.d;
        if (videoPublishEditModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel9 = null;
        }
        MobParam mobParam = new MobParam("video_post_page", shootWay, creationId, strLJIJJ, null, null, null, videoPublishEditModel9.getEditReportModel().getShootEnterFrom());
        VideoPublishEditModel videoPublishEditModel10 = this.d;
        if (videoPublishEditModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel10 = null;
        }
        boolean zLJJLIL = VideoPublishEditModelExtKt.LJJLIL(videoPublishEditModel10);
        VideoPublishEditModel videoPublishEditModel11 = this.d;
        if (videoPublishEditModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel11 = null;
        }
        int type = videoPublishEditModel11.getType();
        VideoPublishEditModel videoPublishEditModel12 = this.d;
        if (videoPublishEditModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel12 = null;
        }
        boolean zLIZ = C017S.LIZ(videoPublishEditModel12.getEditReportModel().getShootWay());
        VideoPublishEditModel videoPublishEditModel13 = this.d;
        if (videoPublishEditModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel13 = null;
        }
        int iLJIIZILJ = VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel13);
        VideoPublishEditModel videoPublishEditModel14 = this.d;
        if (videoPublishEditModel14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel14 = null;
        }
        String strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel14);
        VideoPublishEditModel videoPublishEditModel15 = this.d;
        if (videoPublishEditModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel15 = null;
        }
        int iLJJJJLL = MobUtilsKt.LJJJJLL(videoPublishEditModel15);
        VideoPublishEditModel videoPublishEditModel16 = this.d;
        if (videoPublishEditModel16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel16 = null;
        }
        String awemeId = videoPublishEditModel16.awemeId;
        Intrinsics.checkNotNullExpressionValue(awemeId, "awemeId");
        VideoPublishEditModel videoPublishEditModel17 = this.d;
        if (videoPublishEditModel17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel17 = null;
        }
        Creation creation = videoPublishEditModel17.getCreation();
        if (creation != null) {
            publishComposerBizData = IAVPublishExtensionKt.toPublishComposerBizData(creation);
        } else {
            publishComposerBizData = null;
        }
        publishExtensionManager.LIZJ(c0thg, editAwemeLinearLayout2, bundle, publishOutputLIZ, new ExtensionMisc(str, defaultSelectStickerPoi, pOIModel, microAppModel, c0th9, extensionDataRepo, mobParam, zLJJLIL, Integer.valueOf(type), Boolean.valueOf(zLIZ), false, 0, null, false, "", strLJIL, iLJJJJLL, null, iLJIIZILJ, false, false, awemeId, null, false, publishComposerBizData, this.H, null, null, false, null), new IAVPublishExtension.Callback() { // from class: X.0THd
            @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
            public final void onContentModified() {
            }

            @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
            public final void onLiveRecordChannelChange(int i) {
            }

            @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
            public final void hideLayer() {
                IAVPublishExtension.Callback.DefaultImpls.hideLayer(this);
            }

            @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
            public final void onPrepared() {
                IAVPublishExtension.Callback.DefaultImpls.onPrepared(this);
            }

            @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
            public final void showLayer(View view) {
                IAVPublishExtension.Callback.DefaultImpls.showLayer(this, view);
            }
        });
        VideoPublishEditModel videoPublishEditModel18 = this.d;
        if (videoPublishEditModel18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel18 = null;
        }
        String str2 = videoPublishEditModel18.microAppId;
        if (str2 != null && str2.length() > 0) {
            EditAwemeLinearLayout editAwemeLinearLayout3 = this.l;
            if (editAwemeLinearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionLayout");
                editAwemeLinearLayout3 = null;
            }
            editAwemeLinearLayout3.setInterceptEvent(true);
            EditAwemeLinearLayout editAwemeLinearLayout4 = this.l;
            if (editAwemeLinearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionLayout");
                editAwemeLinearLayout4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editAwemeLinearLayout4, new ACListenerS40S0100000_2(this, 3986));
            extensionDataRepo.getLocationState().setValue(bool2);
            return;
        }
        VideoPublishEditModel videoPublishEditModel19 = this.d;
        if (videoPublishEditModel19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel19 = null;
        }
        if (videoPublishEditModel19.getPOIModel() != null) {
            EditAwemeLinearLayout editAwemeLinearLayout5 = this.l;
            if (editAwemeLinearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionLayout");
                editAwemeLinearLayout5 = null;
            }
            editAwemeLinearLayout5.setInterceptEvent(true);
            EditAwemeLinearLayout editAwemeLinearLayout6 = this.l;
            if (editAwemeLinearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionLayout");
                editAwemeLinearLayout6 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editAwemeLinearLayout6, new ACListenerS40S0100000_2(this, 3987));
            extensionDataRepo.getLocationState().setValue(bool2);
        } else {
            EditAwemeLinearLayout editAwemeLinearLayout7 = this.l;
            if (editAwemeLinearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionLayout");
                editAwemeLinearLayout7 = null;
            }
            editAwemeLinearLayout7.setInterceptEvent(false);
            extensionDataRepo.getLocationState().setValue(bool);
        }
        VideoPublishEditModel videoPublishEditModel20 = this.d;
        if (videoPublishEditModel20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel20 = null;
        }
        CommerceModel commerceModel = videoPublishEditModel20.getCommerceModel();
        if (commerceModel == null || (anchor = commerceModel.getAnchor()) == null) {
            return;
        }
        String from = anchor.getFrom();
        if (from == null) {
            from = "unknown";
        }
        int type2 = anchor.getType();
        String content = anchor.getContent();
        if (content == null) {
            content = "";
        }
        extensionDataRepo.getUpdateAnchor().setValue(new AnchorTransData(from, type2, content, anchor.getTitle(), anchor.getTag(), Integer.valueOf(anchor.getSource()), anchor.getId(), anchor.getIcon(), null));
    }

    public final void FV(int i, Intent intent) {
        Serializable serializableExtra;
        VideoPublishEditModel videoPublishEditModel;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("KEY_VIDEO_COVER_CHOOSE_RESULT");
        } else {
            serializableExtra = null;
        }
        if ((serializableExtra instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) serializableExtra) != null) {
            EditAwemeModel editAwemeModel = this.e;
            if (editAwemeModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
                editAwemeModel = null;
            }
            editAwemeModel.setCoverChanged(true);
            this.d = videoPublishEditModel;
            C750700TQb.LIZ(videoPublishEditModel, new C427870GjO(this), true, null);
        }
    }

    public final void CV(View view, ExpandModule expandModule) {
        VideoPublishEditModel videoPublishEditModel = this.d;
        DmtTextView dmtTextView = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        if (videoPublishEditModel.isImageEditMode()) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.djn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.B = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.djj);
        SimpleDraweeView simpleDraweeView = this.h;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverImageView");
            simpleDraweeView = null;
        }
        DmtTextView dmtTextView2 = this.B;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCoverLayer");
            dmtTextView2 = null;
        }
        C757600Tgx.LIZLLL(contextRequireContext, simpleDraweeView, dmtTextView2);
        DmtTextView dmtTextView3 = this.B;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCoverLayer");
            dmtTextView3 = null;
        }
        dmtTextView3.setText(getString(R.string.__res_0x7f111381));
        DmtTextView dmtTextView4 = this.B;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseCoverLayer");
        } else {
            dmtTextView = dmtTextView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0THY
            {
                super(600L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view2) {
                EditAwemePublishFragment editAwemePublishFragment = this.d;
                editAwemePublishFragment.E = false;
                editAwemePublishFragment.F = true;
                editAwemePublishFragment.JV();
            }
        });
    }

    public final void GV(int i, Intent intent) {
        Serializable serializableExtra;
        VideoPublishEditModel videoPublishEditModel;
        PublishModel publishModel;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        CoverClipParams coverClipParams = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("intent_publish_edit_model");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof VideoPublishEditModel) {
            videoPublishEditModel = (VideoPublishEditModel) serializableExtra;
            if (videoPublishEditModel != null) {
                EditAwemeModel editAwemeModel = this.e;
                if (editAwemeModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
                    editAwemeModel = null;
                }
                editAwemeModel.setCoverChanged(true);
                this.d = videoPublishEditModel;
                C750700TQb.LIZ(videoPublishEditModel, new C427870GjO(this), true, null);
            }
        } else {
            videoPublishEditModel = null;
        }
        VideoPublishEditModel videoPublishEditModel2 = this.d;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel2 = null;
        }
        if (videoPublishEditModel2.getPublishModel().isCoverImageEdited()) {
            DmtTextView dmtTextView = this.B;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseCoverLayer");
                dmtTextView = null;
            }
            dmtTextView.setText(getString(R.string.__res_0x7f11b922));
        }
        if (PublishSelectedCoverOptExperiment.LIZJ()) {
            if (videoPublishEditModel != null && (publishModel = videoPublishEditModel.getPublishModel()) != null && (nleCoverEditDraftModel = publishModel.getNleCoverEditDraftModel()) != null) {
                coverClipParams = nleCoverEditDraftModel.getCoverClipParams();
            }
            IV(C0TEI.LJFF(coverClipParams));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12c4, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        ChargeContentModel chargeContentModel;
        ContentChargeStruct chargeContentInfo;
        PreviewConfig previewConfig;
        ContentChargeStruct chargeContentInfo2;
        PreviewConfig previewConfig2;
        ContentChargeStruct chargeContentInfo3;
        PreviewConfig previewConfig3;
        Serializable serializableExtra;
        VideoPublishEditModel videoPublishEditModel;
        List<ImageEditBean> arrayList;
        String editPath;
        Integer numValueOf;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i2 == 9) {
            zV();
            CreativeMonitorExperiment.LJII("click_confirm_fix_button", new ALambdaS893S0100000_9(this, 578));
            vV();
        } else if (i2 == -1) {
            if (i == 1) {
                FV(i2, intent);
            }
            if (i == 3) {
                GV(i2, intent);
            }
            EditAwemeModel editAwemeModel = null;
            if (i == 8 && intent != null && (numValueOf = Integer.valueOf(intent.getIntExtra("key_trans_request_code", -1))) != null) {
                if (numValueOf.intValue() == 4) {
                    FV(i2, intent);
                } else if (numValueOf.intValue() == 11) {
                    GV(i2, intent);
                }
            }
            if (i == 2) {
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT");
                } else {
                    serializableExtra = null;
                }
                if ((serializableExtra instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) serializableExtra) != null) {
                    EditAwemeModel editAwemeModel2 = this.e;
                    if (editAwemeModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
                        editAwemeModel2 = null;
                    }
                    editAwemeModel2.setCoverChanged(true);
                    VideoPublishEditModel videoPublishEditModel2 = this.d;
                    if (videoPublishEditModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel2 = null;
                    }
                    int imageCurrentIndex = videoPublishEditModel2.getCoverPublishModel().getImageCurrentIndex();
                    this.d = videoPublishEditModel;
                    int imageCurrentIndex2 = videoPublishEditModel.getCoverPublishModel().getImageCurrentIndex();
                    VideoPublishEditModel videoPublishEditModel3 = this.d;
                    if (videoPublishEditModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel3 = null;
                    }
                    ImageAlbumData imageAlbumData = videoPublishEditModel3.getImageAlbumData();
                    if (imageAlbumData == null || (arrayList = imageAlbumData.getImageAlbumItems()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    String str = "";
                    if (arrayList.size() <= imageCurrentIndex2) {
                        editPath = "";
                    } else {
                        editPath = arrayList.get(imageCurrentIndex2).getEditPath();
                    }
                    String[] strArr = new String[3];
                    VideoPublishEditModel videoPublishEditModel4 = this.d;
                    if (videoPublishEditModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel4 = null;
                    }
                    strArr[0] = videoPublishEditModel4.getCoverPublishModel().getVideoCropCoverPath();
                    VideoPublishEditModel videoPublishEditModel5 = this.d;
                    if (videoPublishEditModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel5 = null;
                    }
                    strArr[1] = videoPublishEditModel5.getVideoCoverPath();
                    if (this.f.size() > imageCurrentIndex2) {
                        str = this.f.get(imageCurrentIndex2);
                    }
                    strArr[2] = str;
                    int i3 = 0;
                    while (true) {
                        if (FileUtils.LIZJ(strArr[i3])) {
                            editPath = strArr[i3];
                            Intrinsics.checkNotNull(editPath);
                            break;
                        } else {
                            i3++;
                            if (i3 >= 3) {
                                break;
                            }
                        }
                    }
                    if (imageCurrentIndex != imageCurrentIndex2) {
                        ImageThumbnailContainer imageThumbnailContainer = this.f12628m;
                        if (imageThumbnailContainer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mImagesThumbnailContainer");
                            imageThumbnailContainer = null;
                        }
                        String str2 = this.f.get(imageCurrentIndex);
                        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                        imageThumbnailContainer.LIZ(imageCurrentIndex, str2);
                    }
                    ImageThumbnailContainer imageThumbnailContainer2 = this.f12628m;
                    if (imageThumbnailContainer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mImagesThumbnailContainer");
                        imageThumbnailContainer2 = null;
                    }
                    imageThumbnailContainer2.setCoverIndicator(imageCurrentIndex2);
                    ImageThumbnailContainer imageThumbnailContainer3 = this.f12628m;
                    if (imageThumbnailContainer3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mImagesThumbnailContainer");
                        imageThumbnailContainer3 = null;
                    }
                    imageThumbnailContainer3.LIZ(imageCurrentIndex2, editPath);
                }
            }
            if (i == RequestToken.PAYMENT_SETTING_PAGE.getUniqueCode() && intent != null && intent.hasExtra("payment_setting") && (chargeContentModel = (ChargeContentModel) intent.getParcelableExtra("payment_setting")) != null) {
                EditAwemeModel editAwemeModel3 = this.e;
                if (editAwemeModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
                    editAwemeModel3 = null;
                }
                PaymentReeditData paidVideoInfo = editAwemeModel3.getPaidVideoInfo();
                if (paidVideoInfo != null && (chargeContentInfo3 = paidVideoInfo.getChargeContentInfo()) != null && (previewConfig3 = chargeContentInfo3.previewConfig) != null) {
                    Integer trialTimeType = chargeContentModel.getTrialTimeType();
                    Intrinsics.checkNotNull(trialTimeType);
                    previewConfig3.setType = trialTimeType.intValue();
                }
                EditAwemeModel editAwemeModel4 = this.e;
                if (editAwemeModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
                    editAwemeModel4 = null;
                }
                PaymentReeditData paidVideoInfo2 = editAwemeModel4.getPaidVideoInfo();
                if (paidVideoInfo2 != null && (chargeContentInfo2 = paidVideoInfo2.getChargeContentInfo()) != null && (previewConfig2 = chargeContentInfo2.previewConfig) != null) {
                    Long trialTime = chargeContentModel.getTrialTime();
                    Intrinsics.checkNotNull(trialTime);
                    previewConfig2.endTime = trialTime.longValue();
                }
                EditAwemeModel editAwemeModel5 = this.e;
                if (editAwemeModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
                    editAwemeModel5 = null;
                }
                PaymentReeditData paidVideoInfo3 = editAwemeModel5.getPaidVideoInfo();
                if (paidVideoInfo3 != null && (chargeContentInfo = paidVideoInfo3.getChargeContentInfo()) != null && (previewConfig = chargeContentInfo.previewConfig) != null) {
                    Long trialStartTime = chargeContentModel.getTrialStartTime();
                    Intrinsics.checkNotNull(trialStartTime);
                    previewConfig.startTime = trialStartTime.longValue();
                }
                EditAwemeModel editAwemeModel6 = this.e;
                if (editAwemeModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
                    editAwemeModel6 = null;
                }
                PaymentReeditData paidVideoInfo4 = editAwemeModel6.getPaidVideoInfo();
                if (paidVideoInfo4 != null) {
                    paidVideoInfo4.setExtra(chargeContentModel.getExtra());
                }
                if (chargeContentModel.getAnchorInfos() != null) {
                    EditAwemeModel editAwemeModel7 = this.e;
                    if (editAwemeModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editAwemeModel");
                    } else {
                        editAwemeModel = editAwemeModel7;
                    }
                    PaymentReeditData paidVideoInfo5 = editAwemeModel.getPaidVideoInfo();
                    if (paidVideoInfo5 != null) {
                        paidVideoInfo5.setReeditHistoryItemBindList(chargeContentModel.getAnchorInfos());
                    }
                }
            }
        }
        HV();
        SceneContextTracker.pop(zPush);
    }
}
