package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0GHI;
import X.C0T54;
import X.C0TAY;
import X.C0TD8;
import X.C0TDB;
import X.C0TES;
import X.C0TH3;
import X.C0THC;
import X.C0TI7;
import X.C0TID;
import X.C0TIG;
import X.C0TYL;
import X.C0U2U;
import X.C16YZ;
import X.C1G59;
import X.C2317371Fga;
import X.C702220RZp;
import X.C704590Rde;
import X.C722060SDx;
import X.C723950SLe;
import X.C738390Sr4;
import X.C747690TEm;
import X.C748360THb;
import X.C748520THr;
import X.C751140TRt;
import X.C756220Tej;
import X.C757600Tgx;
import X.C769960U2d;
import X.InterfaceC20847716bI;
import Y.ACListenerS46S0100000_9;
import Y.ACListenerS55S0100000_18;
import Y.AObjectS309S0100000_18;
import Y.ATListenerS624S0100000_18;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.transition.AutoTransition;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.extension.PublishExtensionManager;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVMentionEditText;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IPermissionAction;
import com.ss.android.ugc.aweme.services.publish.MobParam;
import com.ss.android.ugc.aweme.services.publish.TopicData;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.LivePublishFragment;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class LivePublishFragment extends Fragment implements C0TI7, C0TIG, AVPublishExtensionComponent, C16YZ, IPublishService.IPublishDataContainer, SceneInterface {
    public static final /* synthetic */ int D = 0;
    public Keva B;
    public boolean C;
    public PermissionSettingItem c;
    public C0THC e;
    public TitleModule g;
    public C769960U2d h;
    public C0U2U j;
    public RemoteImageView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public View f12569m;
    public View n;
    public HashTagMentionEditText o;
    public VideoPublishEditModel p;
    public boolean q;
    public long r;
    public long x;
    public final MutableLiveData<PermissionWrapper> d = new MutableLiveData<>();
    public final C748520THr f = new C748520THr();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(453));

    /* renamed from: t, reason: collision with root package name */
    public final boolean f12570t = true;
    public String u = "";
    public String v = "";
    public String w = "";
    public String y = "";
    public final ATListenerS624S0100000_18 z = new ATListenerS624S0100000_18(this, 2);
    public final String A = "live_replay";

    @Override // X.C16YZ
    public final List<PoiStruct> Ne() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final int ZF() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final C16YZ dataContainer() {
        return this;
    }

    @Override // X.C16YZ
    public final String getContributionHotSpot() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ String getCoverImagePath() {
        return IPublishService.IPublishDataContainer.CC.$default$getCoverImagePath(this);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getEmbeddingUri() {
        return "";
    }

    @Override // X.C16YZ
    public final Triple<String, Integer, Integer> getPublishCover() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ int getPublishType() {
        return IPublishService.IPublishDataContainer.CC.$default$getPublishType(this);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/ui/LivePublishFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LivePublishFragment";
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ List getTitleTags() {
        return IPublishService.IPublishDataContainer.CC.$default$getTitleTags(this);
    }

    @Override // X.C16YZ
    public final String getTitleText() {
        return "";
    }

    @Override // X.C16YZ
    public final VideoBindMaterial getVideoBindMaterial() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ String getVideoPath() {
        return IPublishService.IPublishDataContainer.CC.$default$getVideoPath(this);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getZipUri() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final boolean hJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final double[] mg(String str) {
        return new double[2];
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final void mobPoiLoadEnd() {
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final void mobPoiLoadStart() {
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final /* synthetic */ void updateTitle(String str) {
        IPublishService.IPublishDataContainer.CC.$default$updateTitle(this, str);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final void xT() {
    }

    @Override // X.C16YZ
    public final String xb() {
        return "";
    }

    @Override // X.C16YZ
    public final String yI() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final IAVMentionEditText mentionEditText() {
        return this.o;
    }

    @Override // X.C16YZ
    public final List<List<String>> Qp() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent
    public final Context getComponentContext() {
        return getActivity();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final List<String> getFilePaths() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final List<Triple<String, String, String>> getImageInfo() {
        return new ArrayList();
    }

    @Override // X.C16YZ
    public final BaseShortVideoContext sE() {
        return vV();
    }

    @Override // X.C16YZ
    public final void GK() {
        if (vV() != null) {
            vV().microAppModel = null;
        }
    }

    @Override // X.C16YZ
    public final String getContentText() {
        String strLJI = xV().LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getTextAsString(...)");
        return strLJI;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getPublishTitleString() {
        String strLJI = xV().LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getTextAsString(...)");
        return strLJI;
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getTitleTagString() {
        String strLJ = xV().LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "getAllHashTagNameAsString(...)");
        return strLJ;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        uV().LJFF();
    }

    public final PublishExtensionManager uV() {
        return (PublishExtensionManager) this.s.getValue();
    }

    public final VideoPublishEditModel vV() {
        VideoPublishEditModel videoPublishEditModel = this.p;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mModel");
        return null;
    }

    public final C0THC wV() {
        C0THC c0thc = this.e;
        if (c0thc != null) {
            return c0thc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPermissionModule");
        return null;
    }

    public final TitleModule xV() {
        TitleModule titleModule = this.g;
        if (titleModule != null) {
            return titleModule;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTitleModule");
        return null;
    }

    @Override // X.C16YZ
    public final void Eq() {
        if (vV() != null) {
            vV().getEditReportModel().setNonCommerceAnchor(null);
        }
    }

    @Override // X.C16YZ
    public final CommerceModel getCommerceModel() {
        if (vV() == null) {
            return null;
        }
        return vV().getCommerceModel();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final int getItemType() {
        if (C0T54.LJ(C722060SDx.LIZ(vV()))) {
            return ICommonFeedService.ItemTypeForAnchor.VIDEO.getRpcValue();
        }
        return ICommonFeedService.ItemTypeForAnchor.IMAGE.getRpcValue();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishService.IPublishDataContainer
    public final String getRecommendTagString() {
        String strLIZ;
        C769960U2d c769960U2d = this.h;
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

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View view = getView();
        Intrinsics.checkNotNull(view);
        zV(view, null);
        super.onDestroyView();
        uV().LJ();
    }

    @Override // X.C16YZ
    public final boolean yB() {
        if (vV() != null) {
            if (!TextUtils.isEmpty(vV().microAppId) || vV().microAppModel != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0TI7
    public final void yT(TitleModule sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.q = true;
    }

    @Override // X.C0TIG
    public final void fp(List<? extends TextExtraStruct> list) {
        if (list == null) {
            return;
        }
        boolean z = true;
        if (this.C && wV().LIZ() != 1) {
            z = false;
        }
        IHashTagService iHashTagService = C2317371Fga.LJIIIZ;
        Iterator<? extends TextExtraStruct> it = list.iterator();
        while (it.hasNext()) {
            iHashTagService.LIZ(it.next().getHashTagName(), z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.r = System.currentTimeMillis();
        if (bundle == null) {
            int iVideoWidth = vV().videoWidth();
            int iVideoHeight = vV().videoHeight();
            float fLJIIIIZZ = C704590Rde.LJIIIIZZ();
            boolean z = false;
            if (SettingsManager.getInstance().getIntValue("use_synthetic_hardcode", 0) == 1) {
                z = true;
            }
            CreativeMonitorExperiment.LJIIJ("aweme_video_record_info", new AObjectS309S0100000_18(new C751140TRt(fLJIIIIZZ, iVideoWidth, iVideoHeight, z), 38));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        wV().LIZJ(outState);
        uV().LJII(outState);
        outState.putSerializable("challenge", this.f.LIZ);
        outState.putBoolean("contentModified", this.q);
    }

    @Override // X.C16YZ
    public final void setCommerceModel(CommerceModel commerceModel) {
        if (vV() != null) {
            vV().setCommerceModel(commerceModel);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPublishData model.commerceModel = ");
            sb.append(vV().getCommerceModel());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        }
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
            if (!C0TYL.LIZIZ(topicData.getName(), String.valueOf(xV().LIZIZ.getText()), xV().LIZIZ.getExternalHashTagList())) {
                TitleModule titleModuleXV = xV();
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = topicData.getName();
                titleModuleXV.LIZIZ(aVChallenge);
            }
        }
    }

    public final void zV(View view, View.OnTouchListener onTouchListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R.id.a55 || view.getId() == R.id.a53) {
            return;
        }
        if (!(view instanceof EditText)) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, onTouchListener);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                zV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, onTouchListener);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v28, types: [X.0THJ] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List list;
        List<TaskMentionedUser> listLIZIZ;
        int i;
        boolean z;
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AutoTransition autoTransition = new AutoTransition();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        activity.getWindow().setSharedElementReenterTransition(autoTransition);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        activity2.getWindow().setSharedElementExitTransition(new AutoTransition());
        zV(view, this.z);
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        Serializable serializable = arguments.getSerializable("args");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) serializable;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
        this.p = videoPublishEditModel;
        C0TH3.LIZ(arguments, vV());
        arguments.getBoolean("enter_record_from_other_platform", false);
        arguments.getBoolean("edit_publish_session_end_together", false);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPublishFragment filter_id_list:");
        sb.append(vV().mCurFilterIds);
        sb.append(" prop_list:");
        sb.append(vV().mStickerID);
        sb.append(" effect_list:");
        sb.append(vV().getEditEffectList());
        sb.append(" info_sticker_list:");
        sb.append(vV().getInfoStickerList());
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        String string = arguments.getString("live_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.v = string;
        String string2 = arguments.getString("video_thum_url", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.u = string2;
        String string3 = arguments.getString(MiPushMessage.KEY_TITLE, "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.w = string3;
        String string4 = arguments.getString("fragment_id", "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.y = string4;
        this.x = arguments.getLong("duration");
        vV().getPublishModel().setText(this.w);
        vV().duration = Long.valueOf(this.x);
        final ExtensionDataRepo extensionDataRepo = (ExtensionDataRepo) ViewModelProviders.of(this).get(ExtensionDataRepo.class);
        PermissionSettingItem permissionSettingItem = (PermissionSettingItem) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s___res_0x7f0a7ed7);
        this.c = permissionSettingItem;
        Intrinsics.checkNotNull(permissionSettingItem);
        permissionSettingItem.LIZ(new ACListenerS46S0100000_9(this, 32));
        this.e = new C0THC(this, this.c);
        wV().LJFF(vV().fromDraft() ? 1 : 0, new C0TAY() { // from class: X.0THu
            @Override // X.C0TAY
            public final void LIZ() {
            }

            @Override // X.C0TAY
            public final void LIZIZ() {
            }
        });
        wV().LJ = new C0TID() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.LivePublishFragment$init$3
            @Override // X.C0TID
            public final void LIZ(C747690TEm result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.onSelectPrivacySettingEvent(result.LIZ, result.LIZLLL, result.LJ);
                this.LIZ.d.setValue(new PermissionWrapper(result.LIZ, result.LIZIZ, result.LIZJ, result.LJI, false, 0, null));
                this.LIZ.vV().getEditPermissionModel().setAllowRecommend(result.LIZJ);
                try {
                    CreativeMonitorExperiment.LJII("scope_control", new ALambdaS901S0100000_17(result, 196));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.LivePublishFragment$init$3", "onPermissionSet", "java/lang/Exception", ProfileManager.VERSION);
                    C0GHI c0ghi2 = C0GHI.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPermissionSet json error: ");
                    sb2.append(e);
                    C1G59.LJI(c0ghi2, StringBuilderCache.release(sb2));
                }
            }
        };
        this.d.observe(getViewLifecycleOwner(), new Observer() { // from class: X.0TAb
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                final PermissionWrapper permissionWrapper = (PermissionWrapper) obj;
                if (permissionWrapper != null) {
                    final ExtensionDataRepo extensionDataRepo2 = extensionDataRepo;
                    final LivePublishFragment livePublishFragment = this;
                    final int permission = permissionWrapper.getPermission();
                    if (extensionDataRepo2.getUpdateAnchor().getValue() != null) {
                        extensionDataRepo2.setIPermissionAction(new IPermissionAction() { // from class: X.0TAa
                            @Override // com.ss.android.ugc.aweme.services.publish.IPermissionAction
                            public final void cancel() {
                                LivePublishFragment livePublishFragment2 = livePublishFragment;
                                livePublishFragment2.d.setValue(new PermissionWrapper(livePublishFragment2.wV().LIZ(), permissionWrapper.getExcludeUserList(), permissionWrapper.getAllowRecommend(), permissionWrapper.getPartSeeUserList(), false, 0, null));
                            }

                            @Override // com.ss.android.ugc.aweme.services.publish.IPermissionAction
                            public final void confirm() {
                                if (permission == 1) {
                                    extensionDataRepo2.getUpdateAnchor().setValue(null);
                                }
                                C0THC c0thcWV = livePublishFragment.wV();
                                int i3 = permission;
                                PermissionWrapper permissionWrapper2 = permissionWrapper;
                                c0thcWV.LIZLLL(i3, permissionWrapper2, permissionWrapper2.getAllowRecommend());
                            }
                        });
                        if (extensionDataRepo2.getShowPermissionAction() != null) {
                            Function1<Integer, Boolean> showPermissionAction = extensionDataRepo2.getShowPermissionAction();
                            Intrinsics.checkNotNull(showPermissionAction);
                            if (!showPermissionAction.invoke(Integer.valueOf(permission)).booleanValue()) {
                                C0THC c0thcWV = livePublishFragment.wV();
                                c0thcWV.LIZJ.LJIIIZ(permission, permissionWrapper.getExcludeUserList(), permissionWrapper.getAllowRecommend());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    livePublishFragment.wV().LIZLLL(permission, permissionWrapper, permissionWrapper.getAllowRecommend());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x_res_0x7f0a0c61), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eco), "findViewById(...)");
        this.f12569m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a55);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a53);
        HashTagMentionEditText hashTagMentionEditText = (HashTagMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hi9);
        this.o = hashTagMentionEditText;
        Intrinsics.checkNotNull(hashTagMentionEditText);
        hashTagMentionEditText.requestFocus();
        HashTagMentionEditText hashTagMentionEditText2 = this.o;
        if (hashTagMentionEditText2 != null) {
            hashTagMentionEditText2.setOnExtraListListener(this);
        }
        HashTagMentionEditText hashTagMentionEditText3 = this.o;
        Intrinsics.checkNotNull(hashTagMentionEditText3);
        this.g = new TitleModule(this, hashTagMentionEditText3, this.f12569m, this.n, false);
        this.h = new C769960U2d(vV(), null, xV(), view, null, true, null);
        this.j = new C0U2U(this, vV(), xV(), view, new InterfaceC20847716bI() { // from class: X.0THJ
            @Override // X.InterfaceC20847716bI
            public final void LLJI() {
                C723950SLe.LIZ(this.a.getActivity());
            }

            @Override // X.InterfaceC20847716bI
            public final void LJJJJ(User user) {
                this.a.xV().LJIIL(user);
                C0U2U c0u2u = this.a.j;
                if (c0u2u == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("atFriendModule");
                    c0u2u = null;
                }
                c0u2u.LIZ();
            }
        });
        xV().LJIIZILJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i2v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (vV().fromDraft() && vV().getVideoCoverPath() != null) {
            FileUtils.LJIJI(vV().getVideoCoverPath());
            vV().generateVideoCoverPath(vV().getEditContextModel().getCreationId());
        }
        if (!TextUtils.isEmpty(this.u)) {
            RemoteImageView remoteImageView = this.k;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoThumbImageView");
                remoteImageView = null;
            }
            TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.0THL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RemoteImageView remoteImageView2 = this.a.k;
                    RemoteImageView remoteImageView3 = null;
                    if (remoteImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoThumbImageView");
                        remoteImageView2 = null;
                    }
                    LivePublishFragment livePublishFragment = this.a;
                    String str = livePublishFragment.u;
                    RemoteImageView remoteImageView4 = livePublishFragment.k;
                    if (remoteImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoThumbImageView");
                        remoteImageView4 = null;
                    }
                    int width = remoteImageView4.getWidth();
                    RemoteImageView remoteImageView5 = this.a.k;
                    if (remoteImageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoThumbImageView");
                    } else {
                        remoteImageView3 = remoteImageView5;
                    }
                    AVFrescoHelper.bindImage(remoteImageView2, str, width, remoteImageView3.getHeight());
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u5u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_a)).setImageResource(R.drawable.__res_0x7f082a1c);
        LinearLayout linearLayout = this.l;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPublishButton");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS55S0100000_18(this, 26));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        RemoteImageView remoteImageView2 = this.k;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoThumbImageView");
            remoteImageView2 = null;
        }
        C757600Tgx.LIZLLL(contextRequireContext, remoteImageView2, null);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View view2 = this.f12569m;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        View view3 = this.n;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        C757600Tgx.LIZJ(contextRequireContext2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (DmtTextView) view2, (DmtTextView) view3, null);
        List<AVChallenge> challenges = vV().getChallenges();
        if (challenges != null && !challenges.isEmpty()) {
            this.f.LIZ = challenges.get(0);
        }
        C2317371Fga.LJIIL.getClass();
        new C748360THb().LIZ(Boolean.valueOf(PrivacyPermissionService.LIZIZ.LJJIII(Integer.valueOf(vV().isPrivate()))));
        C0TD8.LIZJ(vV());
        this.d.setValue(vV().getEditPermissionModel().toPermissionWrapper(C0TDB.LJIILIIL(vV())));
        String text = vV().getPublishModel().getText();
        if (text != null) {
            int length = text.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length) {
                if (!z3) {
                    i2 = i3;
                } else {
                    i2 = length;
                }
                if (Intrinsics.compare((int) text.charAt(i2), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i3++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (text.subSequence(i3, length + 1).toString().length() == 0) {
                PublishModel publishModel = vV().getPublishModel();
                int length2 = text.length() - 1;
                int i4 = 0;
                boolean z4 = false;
                while (i4 <= length2) {
                    if (!z4) {
                        i = i4;
                    } else {
                        i = length2;
                    }
                    if (Intrinsics.compare((int) text.charAt(i), 32) <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z4) {
                        if (!z) {
                            z4 = true;
                        } else {
                            i4++;
                        }
                    } else if (!z) {
                        break;
                    } else {
                        length2--;
                    }
                }
                publishModel.setText(text.subSequence(i4, length2 + 1).toString());
            }
        }
        xV().LIZIZ.setText(text);
        TitleModule titleModuleXV = xV();
        String creationId = vV().getEditContextModel().getCreationId();
        titleModuleXV.LJ = creationId;
        HashTagMentionEditText hashTagMentionEditText4 = titleModuleXV.LIZIZ;
        if (hashTagMentionEditText4 != null) {
            hashTagMentionEditText4.setCreationId(creationId);
        }
        xV().LJIILJJIL = vV();
        if (vV().isDuet()) {
            xV().LJIILLIIL(1);
        } else if (vV().isReaction()) {
            xV().LJIILLIIL(2);
        }
        vV().getStructList();
        xV().LJIILJJIL(vV().getStructList());
        xV().LIZ(vV().getChallenges());
        if (vV().getStickerChallenge() != null && !vV().getStickerChallenge().infoStickerChallenges().isEmpty()) {
            Collection<AVChallenge> collectionInfoStickerChallenges = vV().getStickerChallenge().infoStickerChallenges();
            ArrayList arrayList = new ArrayList();
            if (vV().getChallenges() != null && !vV().getChallenges().isEmpty()) {
                for (AVChallenge aVChallenge : collectionInfoStickerChallenges) {
                    if (aVChallenge != null && !vV().getChallenges().contains(aVChallenge)) {
                        arrayList.add(aVChallenge);
                    }
                }
            } else {
                arrayList.addAll(collectionInfoStickerChallenges);
            }
            xV().LIZ(arrayList);
        }
        if (!CollectionUtils.isEmpty(vV().getChallenges())) {
            for (AVChallenge aVChallenge2 : vV().getChallenges()) {
                if (aVChallenge2 != null && (listLIZIZ = C702220RZp.LIZIZ(aVChallenge2)) != null && !listLIZIZ.isEmpty()) {
                    for (TaskMentionedUser taskMentionedUser : listLIZIZ) {
                        xV().LIZJ(taskMentionedUser.getNickname(), taskMentionedUser.getUserId(), taskMentionedUser.getSecUid());
                    }
                }
            }
        }
        if (vV().mentionUserModel != null) {
            ExtraMentionUserModel mentionUserModel = vV().mentionUserModel;
            Intrinsics.checkNotNullExpressionValue(mentionUserModel, "mentionUserModel");
            List<User> listLIZIZ2 = C756220Tej.LIZIZ(mentionUserModel);
            if (listLIZIZ2 != null && !listLIZIZ2.isEmpty()) {
                for (User user : listLIZIZ2) {
                    if (user != null) {
                        xV().LIZLLL(user);
                    }
                }
            }
        }
        xV().LIZIZ.LJIIZILJ(true);
        if (bundle != null) {
            MutableLiveData<PermissionWrapper> mutableLiveData = this.d;
            int i5 = bundle.getInt("permission");
            Serializable serializable2 = bundle.getSerializable("excludeUserList");
            if (serializable2 instanceof List) {
                list = (List) serializable2;
            } else {
                list = null;
            }
            mutableLiveData.setValue(new PermissionWrapper(i5, list, 0, null, false, 0, null));
            this.q = bundle.getBoolean("contentModified");
        }
        PublishExtensionManager publishExtensionManagerUV = uV();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h4w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        publishExtensionManagerUV.LIZJ(this, (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, bundle, C0TES.LIZ(vV()), new ExtensionMisc(vV().poiData, vV().defaultSelectStickerPoi, vV().getPOIModel(), vV().microAppModel, this, extensionDataRepo, new MobParam("video_post_page", vV().getEditReportModel().getShootWay(), vV().getEditContextModel().getCreationId(), VideoPublishEditModelExtKt.LJIJJ(vV()), null, null, null, vV().getEditReportModel().getShootEnterFrom()), false, 0, Boolean.valueOf(vV().fromDraft()), false, 0, vV().getEditReportModel().getActivityExtraJson(), false, "", VideoPublishEditModelExtKt.LJIL(vV()), 0, null, -1, true, false, "", null, false, null, this, null, null, false, null), new IAVPublishExtension.Callback() { // from class: X.0THW
            @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
            public final void onLiveRecordChannelChange(int i6) {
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
            public final void onContentModified() {
                this.LIZ.q = true;
            }

            @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
            public final void showLayer(View view4) {
                IAVPublishExtension.Callback.DefaultImpls.showLayer(this, view4);
            }
        });
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vge), "findViewById(...)");
        ArrayList<C0TI7> arrayList2 = xV().LJIILLIIL;
        Preconditions.checkNotNull(this);
        arrayList2.add(this);
        HashTagMentionEditText hashTagMentionEditText5 = this.o;
        Intrinsics.checkNotNull(hashTagMentionEditText5);
        hashTagMentionEditText5.setHint((CharSequence) ABManager.getInstance().getStringValue(true, "publish_page_video_default_description", 31744, "添加作品描述.."));
        C723950SLe.LIZ(getActivity());
        C769960U2d c769960U2d = this.h;
        if (c769960U2d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
            c769960U2d = null;
        }
        c769960U2d.LIZLLL(this, C738390Sr4.LJ(vV()));
        EditPagePrePublishController.LIZIZ(vV(), "live_publish_page");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1293, viewGroup, false);
        Keva repo = Keva.getRepo("live_publish_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.B = repo;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void onSelectPrivacySettingEvent(int i, String str, int i2) {
        if (!TextUtils.equals(str, "click_confirm") && !TextUtils.equals(str, "auto")) {
            return;
        }
        PublishMobHelper.LJIJJLI(i, vV(), "video_post_page", -1, str, i2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            if (i2 == -1) {
                if (intent != null) {
                    Serializable serializableExtra = intent.getSerializableExtra("challenge");
                    Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.AVChallenge");
                    this.f.LIZ = (AVChallenge) serializableExtra;
                }
            } else {
                this.f.LIZ = null;
            }
        } else if (i == 2) {
            if (i2 == -1 && intent != null) {
                int intExtra = intent.getIntExtra("extra.PERMISSION", 0);
                onSelectPrivacySettingEvent(intExtra, "click_confirm", 0);
                this.d.setValue(new PermissionWrapper(intent.getIntExtra("extra.PERMISSION", 0), null, 0, null, false, 0, null));
                try {
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("scope_control");
                    mobClickObtain.setLabelName("edit_page");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("to_status", PrivacyPermissionService.LIZIZ.getVisiblePermissionDesc(intExtra, false, "public"));
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNull(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    mobClickObtain.setJsonObject(new JSONObject(mapBuilder));
                    MobClickHelper.onEvent(mobClickObtain);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.liv133", "com_ss_android_ugc_aweme_shortvideo_ui_LivePublishFragment_fork_by_sceneContext_onActivityResult", "java/lang/Exception", ProfileManager.VERSION);
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("json error: ");
                    sb.append(e);
                    C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
                }
            }
        } else if (i == 3 && i2 == -1) {
            xV().LJIIJJI(intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
