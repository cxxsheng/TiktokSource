package com.ss.android.ugc.aweme.serviceimpl;

import X.AbstractC2274651Dts;
import X.C0GHI;
import X.C0GW1;
import X.C0SFV;
import X.C0SZY;
import X.C0T0S;
import X.C0TQX;
import X.C0TUH;
import X.C1AOY;
import X.C1G59;
import X.C2036307ra;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C2317371Fga;
import X.C502030Jfi;
import X.C502410JgK;
import X.C520050KKy;
import X.C529290Kia;
import X.C530480KkV;
import X.C550590Lbq;
import X.C712410RqG;
import X.C715470RvC;
import X.C721440SBn;
import X.C749220TKj;
import X.C750130TNw;
import X.C751360TSp;
import X.C754890Tca;
import X.C756530TfE;
import X.C762700TpB;
import X.C762740TpF;
import X.InterfaceC1098730eaa;
import X.InterfaceC1098740eab;
import X.InterfaceC1370120leJ;
import X.InterfaceC721410SBk;
import X.InterfaceC727310SYc;
import X.InterfaceC744470T2c;
import X.InterfaceC744940T3x;
import X.InterfaceC765180TtB;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmResult;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageParam;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageResult;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.familiar.EditActionHook;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.SaveBtnConfig;
import com.ss.android.ugc.aweme.familiar.ShareBtnConfig;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.following.videoqa.IVideoQAService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverElementBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverLocalMobBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverMobBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverTaskFinishEvent;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressBarScene;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressBarViewModel;
import com.ss.android.ugc.aweme.progressbar.switch1.ImagesEditSwitchComponent;
import com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.AICoverManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniUiConfigData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsViewModel;
import com.ss.android.ugc.aweme.sticker.text.DMTEditStickerMgr;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.videoquality.processor2.EditStageAllSceneVideoSizeProcessor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr;
import com.ss.android.ugc.gamora.editor.image.mob.CoverEditMobHelper;
import com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper;
import com.ss.android.ugc.gamora.editor.text.util.OriginTextSyntheticTask;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerComponentV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerViewModelV2;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.android.vesdk.VERectF;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.QuestionStickerStruct;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.AFLambdaS430S0000000_17;
import kotlin.jvm.internal.ALambdaS13S0401000_17;
import kotlin.jvm.internal.ALambdaS16S0000100_9;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class CreativeEditServiceImpl implements InterfaceC744470T2c {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(108));

    @Override // X.InterfaceC744470T2c
    public final void LJJJJJL() {
    }

    @Override // X.InterfaceC744470T2c
    public final HashMap<String, StickerItemModel> LJJIIJ() {
        return SubtitleExtentionsKt.LIZJ;
    }

    @Override // X.InterfaceC744470T2c
    public final HashMap<Integer, StickerItemModel> LJJJJIZL() {
        return SubtitleExtentionsKt.LIZIZ;
    }

    @Override // X.InterfaceC744470T2c
    public final Class<? extends FragmentActivity> getVideoEditActivityClass() {
        return VEVideoPublishEditActivity.class;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022c  */
    @Override // X.InterfaceC744470T2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r22, org.json.JSONArray r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2055
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl.LJJIJL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, org.json.JSONArray):void");
    }

    @Override // X.InterfaceC744470T2c
    public final NLECloudCompilerHelper LJJJJLI() {
        Lazy<NLECloudCompilerHelper> lazy = NLECloudCompilerHelper.LJ;
        return C530480KkV.LIZ();
    }

    @Override // X.InterfaceC744470T2c
    public final AtFriendsViewModel LJJJLZIJ() {
        return new AtFriendsViewModel();
    }

    @Override // X.InterfaceC744470T2c
    public final InterfaceC727310SYc ce() {
        return (InterfaceC727310SYc) this.LIZ.getValue();
    }

    @Override // X.InterfaceC744470T2c
    public final void LIZIZ() {
        Iterator<Runnable> it = C754890Tca.LIZ.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        C754890Tca.LIZ.clear();
    }

    @Override // X.InterfaceC744470T2c
    public final C0T0S LJII() {
        EffectTextMgr effectTextMgrLIZJ = C2268221DjV.LIZ().LJJJLIIL().LIZJ();
        if (effectTextMgrLIZJ != null) {
            return effectTextMgrLIZJ.LJIIJ;
        }
        return null;
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIJIL() {
        try {
            DMTEditStickerMgr.LIZ();
            DMTEditTextStickerMgr.LIZ();
            DMTEditTextStickerMgr.LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser3.cre9", "edstimgin", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(e, "editStickerMgrInit");
        }
    }

    @Override // X.InterfaceC744470T2c
    public final boolean LJJIJ(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof VEVideoPublishEditActivity;
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIIJJI(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C750130TNw.LJFF(model);
    }

    @Override // X.InterfaceC744470T2c
    public final boolean LJIJJ(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return C762700TpB.LIZ(model);
    }

    @Override // X.InterfaceC744470T2c
    public final boolean LJIL(VideoPublishEditModel videoModel) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        return C0TUH.LIZ(videoModel);
    }

    @Override // X.InterfaceC744470T2c
    public final boolean LJJ(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return C762700TpB.LIZIZ(model);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJI(Scene scene) {
        if (scene instanceof ImagesProgressBarScene) {
            ((ImagesProgressBarScene) scene).resume();
        }
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIL(Scene scene) {
        if (scene instanceof ImagesProgressBarScene) {
            ((ImagesProgressBarScene) scene).pause(true);
        }
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIZ(String str) {
        if (str != null) {
            ArrayList<String> arrayList = AICoverManager.LIZ;
            AICoverManager.LIZIZ.remove(str);
            AICoverManager.LIZJ.remove(str);
        }
    }

    @Override // X.InterfaceC744470T2c
    public final List<C715470RvC> LJJJJZ(VideoPublishEditModel editMode) {
        Intrinsics.checkNotNullParameter(editMode, "editMode");
        return RecommendFrameCommonHelper.LIZ(editMode);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null) {
            infiniPackData.setMode(InfiniPackMode.SINGLE_VIDEO);
        }
    }

    @Override // X.InterfaceC744470T2c
    public final Class<? extends FragmentActivity> LJJJ(Integer num) {
        int i = C762740TpF.LIZ;
        if (num != null) {
            HashMap<Integer, Class<? extends FragmentActivity>> map = C762740TpF.LIZIZ;
            if (map.containsKey(num)) {
                return map.get(num);
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC744470T2c
    public final String LJI(List<InfiniPackData> imageEditList) {
        Intrinsics.checkNotNullParameter(imageEditList, "imageEditList");
        List<InterfaceC1370120leJ> list = new C1AOY().LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageEditList, 10));
        for (InfiniPackData infiniPackData : imageEditList) {
            String strLJIIIZ = ImageAdjustMobClick.LJIIIZ(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getOriginWidth(), ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getOriginHeight());
            InfiniAdjustData adjustData = infiniPackData.getAdjustData();
            if (adjustData.hasAdjust() && adjustData.getSelectedRatioIndex() != 0) {
                strLJIIIZ = list.get(adjustData.getSelectedRatioIndex()).getDesc();
            }
            arrayList.add(strLJIIIZ);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744470T2c
    public final String LJIJI(List<ImageEditBean> imageEditList) {
        Intrinsics.checkNotNullParameter(imageEditList, "imageEditList");
        List<InterfaceC1370120leJ> list = new C1AOY().LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageEditList, 10));
        for (ImageEditBean imageEditBean : imageEditList) {
            String strLJIIIZ = ImageAdjustMobClick.LJIIIZ(imageEditBean.getWidth(), imageEditBean.getHeight());
            ImageAdjustInfo imageAdjustInfo = imageEditBean.getImageAdjustInfo();
            if (imageAdjustInfo != null && !imageAdjustInfo.isInit()) {
                strLJIIIZ = imageAdjustInfo.getSelectedIndex() != 0 ? list.get(imageAdjustInfo.getSelectedIndex()).getDesc() : ImageAdjustMobClick.LJIIIZ((int) imageAdjustInfo.getResultWidth(), (int) imageAdjustInfo.getResultHeight());
            }
            arrayList.add(strLJIIIZ);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJJLIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        creationData.getPassThroughData().setReeditFromDraft(true);
        creationData.setRestoreType(1);
        InfiniUiConfigData uiConfigData = creationData.getUiConfigData();
        ShareBtnConfig shareBtnConfig = new ShareBtnConfig();
        shareBtnConfig.setVisibility(8);
        uiConfigData.setShareBtnConfig(shareBtnConfig);
        InfiniUiConfigData uiConfigData2 = creationData.getUiConfigData();
        QuickPublishBtnConfig quickPublishBtnConfig = new QuickPublishBtnConfig();
        quickPublishBtnConfig.setVisibility(8);
        uiConfigData2.setQuickPublishBtnConfig(quickPublishBtnConfig);
        InfiniUiConfigData uiConfigData3 = creationData.getUiConfigData();
        SaveBtnConfig saveBtnConfig = new SaveBtnConfig();
        saveBtnConfig.setVisibility(8);
        uiConfigData3.setSaveBtnConfig(saveBtnConfig);
        InfiniUiConfigData uiConfigData4 = creationData.getUiConfigData();
        EditNextBtnConfig editNextBtnConfig = new EditNextBtnConfig();
        editNextBtnConfig.setVisibility(0);
        EditActionHook editActionHook = new EditActionHook();
        editActionHook.setHook(AFLambdaS430S0000000_17.get$arr$(0));
        editNextBtnConfig.setActionHook(editActionHook);
        uiConfigData4.setNextBtnConfig(editNextBtnConfig);
        creationData.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(520)));
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIILL(CreationData creationData) {
        StorySourceType storySourceType;
        UnModifyPublishParams unmodifiablePublishParams;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        UnModifyPublishParams unmodifiablePublishParams2 = creationData.getPublishModel().getUnmodifiablePublishParams();
        if (unmodifiablePublishParams2 != null && unmodifiablePublishParams2.getStorySourceType() != null) {
            int iIntValue = unmodifiablePublishParams2.getStorySourceType().intValue();
            StorySourceType.Companion.getClass();
            if (iIntValue >= StorySourceType.SHARE_MUSIC.getType() && unmodifiablePublishParams2.getStorySourceType().intValue() <= StorySourceType.NEW_USER_STORY.getType()) {
                return;
            }
        }
        if (creationData.getSocialData().getExtraSocialExpressType() == 5) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_MUSIC;
        } else if (creationData.getSocialData().getExtraSocialExpressType() == 6) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_SELF_VIDEO;
        } else if (creationData.getSocialData().getExtraSocialExpressType() == 7) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_OTHERS_VIDEO;
        } else if (CreationReviewerExtKt.LLJLL(creationData)) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.BIRTHDAY_STORY;
        } else if (CreationReviewerExtKt.LLJL(creationData)) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.AVATAR_STORY;
        } else if (CreationReviewerExtKt.LLZLLLL(creationData)) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SIGNATURE_STORY;
        } else if (creationData.getSocialData().getExtraSocialExpressType() == 9) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_OTHERS_VIDEO;
        } else {
            if (!CreationReviewerExtKt.LLLIIIL(creationData)) {
                return;
            }
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_COMMODITY_TYPE;
        }
        if (storySourceType == null) {
            return;
        }
        if (creationData.getPublishModel().getUnmodifiablePublishParams() == null) {
            unmodifiablePublishParams = new UnModifyPublishParams();
        } else {
            unmodifiablePublishParams = creationData.getPublishModel().getUnmodifiablePublishParams();
        }
        unmodifiablePublishParams.setStorySourceType(Integer.valueOf(storySourceType.getType()));
        creationData.getPublishModel().setUnmodifiablePublishParams(unmodifiablePublishParams);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJJJJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (creationData.getLiveModel() != null && !creationData.fromDraft() && creationData.getLiveModel().getPublishChannel() == 2 && creationData.getPublishModel().getText() != null && creationData.getPublishModel().getText().length() > 0 && !Lists.isEmpty(creationData.getPublishModel().getTextExtra())) {
            StringBuilder sb = new StringBuilder(creationData.getPublishModel().getText());
            int size = creationData.getPublishModel().getTextExtra().size();
            while (true) {
                size--;
                if (size >= 0) {
                    TextExtraStruct textExtraStruct = creationData.getPublishModel().getTextExtra().get(size);
                    if (textExtraStruct.getType() == 0) {
                        sb.delete(textExtraStruct.getStart(), textExtraStruct.getEnd() + 1);
                        int end = (textExtraStruct.getEnd() - textExtraStruct.getStart()) + 1;
                        creationData.getPublishModel().getTextExtra().remove(size);
                        for (int i = 0; i < creationData.getPublishModel().getTextExtra().size(); i++) {
                            TextExtraStruct textExtraStruct2 = creationData.getPublishModel().getTextExtra().get(i);
                            if (textExtraStruct2.getStart() >= textExtraStruct.getStart()) {
                                textExtraStruct2.setStart(textExtraStruct2.getStart() - end);
                                textExtraStruct2.setEnd(textExtraStruct2.getEnd() - end);
                                creationData.getPublishModel().getTextExtra().set(i, textExtraStruct2);
                            }
                        }
                    }
                } else {
                    creationData.getPublishModel().setText(sb.toString());
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJJJZI(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.livePublishModel != null && !model.fromDraft() && model.livePublishModel.getPublishChannel() == 2 && model.getPublishModel().getText() != null && model.getPublishModel().getText().length() > 0 && !Lists.isEmpty(model.getStructList())) {
            StringBuilder sb = new StringBuilder(model.getPublishModel().getText());
            int size = model.getStructList().size();
            while (true) {
                size--;
                if (size >= 0) {
                    TextExtraStruct textExtraStruct = model.getStructList().get(size);
                    if (textExtraStruct.getType() == 0) {
                        sb.delete(textExtraStruct.getStart(), textExtraStruct.getEnd() + 1);
                        int end = (textExtraStruct.getEnd() - textExtraStruct.getStart()) + 1;
                        model.getStructList().remove(size);
                        for (int i = 0; i < model.getStructList().size(); i++) {
                            TextExtraStruct textExtraStruct2 = model.getStructList().get(i);
                            if (textExtraStruct2.getStart() >= textExtraStruct.getStart()) {
                                textExtraStruct2.setStart(textExtraStruct2.getStart() - end);
                                textExtraStruct2.setEnd(textExtraStruct2.getEnd() - end);
                                model.getStructList().set(i, textExtraStruct2);
                            }
                        }
                    }
                } else {
                    model.getPublishModel().setText(sb.toString());
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3 A[EDGE_INSN: B:159:0x00a3->B:37:0x00a3 BREAK  A[LOOP:2: B:70:0x011e->B:160:?], EDGE_INSN: B:156:0x00a3->B:37:0x00a3 BREAK  A[LOOP:1: B:64:0x0109->B:157:?], EDGE_INSN: B:151:0x00a3->B:37:0x00a3 BREAK  A[LOOP:0: B:76:0x0134->B:152:0x0134]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3 A[EDGE_INSN: B:159:0x00a3->B:37:0x00a3 BREAK  A[LOOP:2: B:70:0x011e->B:160:?], EDGE_INSN: B:156:0x00a3->B:37:0x00a3 BREAK  A[LOOP:1: B:64:0x0109->B:157:?]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3 A[EDGE_INSN: B:159:0x00a3->B:37:0x00a3 BREAK  A[LOOP:2: B:70:0x011e->B:160:?]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0168  */
    /* JADX WARN: Type inference failed for: r0v106, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC744470T2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJII(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl.LJJII(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIFFI(VideoPublishEditModel model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        CoverEditMobHelper.LIZ(model, "preview_page", i, false);
    }

    @Override // X.InterfaceC744470T2c
    public final EditStageAllSceneVideoSizeProcessor LJJIIJZLJL(VideoPublishEditModel model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        return C756530TfE.LIZ(model, z);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIJIIJI(FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        VEVideoPublishEditActivity.f5(activity, intent);
    }

    @Override // X.InterfaceC744470T2c
    public final boolean LJJJJ(VideoPublishEditModel model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        return C751360TSp.LJIIIIZZ(model, z);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJJJI(Context context, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        C751360TSp.LJIIJ(context, model);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJJLL(String vid, String aid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        SubtitleExtentionsKt.LIZJ(vid, aid);
    }

    @Override // X.InterfaceC744470T2c
    public final VideoPublishEditModel LIZ(Intent intent, String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoPublishEditModel videoPublishEditModelLJII = C750130TNw.LJII(intent);
        Intrinsics.checkNotNullExpressionValue(videoPublishEditModelLJII, "fromIntent(...)");
        return videoPublishEditModelLJII;
    }

    @Override // X.InterfaceC744470T2c
    public final void LIZJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, VEVideoPublishEditActivity.class);
        Lazy lazy = EnterOldEditPageMarker.LIZ;
        EnterOldEditPageMarker.LIZJ("CutSameTemplateLogicPresenter.startCutSameToEditActivity", new IllegalAccessException("setEditActivityPageClass"));
    }

    @Override // X.InterfaceC744470T2c
    public final void LJ(final CreationData creationData, String str) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.publishcallback.VideoReplyPublishCallback$addPublishCallback$2
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "VideoReply";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str2, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel model) {
                ICommentService iCommentService;
                Intrinsics.checkNotNullParameter(model, "model");
                CommentVideoModel commentVideoModelLIZ = C749220TKj.LIZ(model);
                if (C749220TKj.LIZJ(model) && i < 100 && commentVideoModelLIZ != null && commentVideoModelLIZ.getPublishInCommentPanel() && (iCommentService = (ICommentService) ServiceManager.get().getService(ICommentService.class)) != null) {
                    Aweme aweme = new Aweme();
                    Video video = new Video();
                    UrlModel urlModel = new UrlModel();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(C749220TKj.LIZIZ(model));
                    urlModel.setUrlList(arrayList);
                    video.setCover(urlModel);
                    aweme.setVideo(video);
                    ICommentService.DefaultImpls.updateVideoReplyPublishProgress$default(iCommentService, null, commentVideoModelLIZ, null, aweme, i, null, 32, null);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onFinish(com.ss.android.ugc.aweme.shortvideo.publish.EndResult r16, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r17) {
                /*
                    Method dump skipped, instructions count: 252
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.publishcallback.VideoReplyPublishCallback$addPublishCallback$2.onFinish(com.ss.android.ugc.aweme.shortvideo.publish.EndResult, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel):void");
            }
        }, str);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIILIIL(int i, FragmentActivity fragmentActivity) {
        if (fragmentActivity instanceof VEVideoPublishEditActivity) {
            VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) fragmentActivity;
            vEVideoPublishEditActivity.k.setBackgroundColor(i);
            vEVideoPublishEditActivity.l.setBackgroundColor(i);
        }
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIIZILJ(final VideoPublishEditModel videoPublishEditModel, String str) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.publishcallback.VideoReplyPublishCallback$addPublishCallback$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "VideoReply";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str2, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel model) {
                ICommentService iCommentService;
                Intrinsics.checkNotNullParameter(model, "model");
                CommentVideoModel commentVideoModelLIZ = C749220TKj.LIZ(model);
                if (C749220TKj.LIZJ(model) && i < 100 && commentVideoModelLIZ != null && commentVideoModelLIZ.getPublishInCommentPanel() && (iCommentService = (ICommentService) ServiceManager.get().getService(ICommentService.class)) != null) {
                    Aweme aweme = new Aweme();
                    Video video = new Video();
                    UrlModel urlModel = new UrlModel();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(C749220TKj.LIZIZ(model));
                    urlModel.setUrlList(arrayList);
                    video.setCover(urlModel);
                    aweme.setVideo(video);
                    ICommentService.DefaultImpls.updateVideoReplyPublishProgress$default(iCommentService, null, commentVideoModelLIZ, null, aweme, i, null, 32, null);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onFinish(com.ss.android.ugc.aweme.shortvideo.publish.EndResult r14, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r15) {
                /*
                    Method dump skipped, instructions count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.publishcallback.VideoReplyPublishCallback$addPublishCallback$1.onFinish(com.ss.android.ugc.aweme.shortvideo.publish.EndResult, com.ss.android.ugc.aweme.shortvideo.publish.PublishModel):void");
            }
        }, str);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIJ(final VideoPublishEditModel videoPublishEditModel, String str) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.publishcallback.VideoQAPublishCallback$addPublishCallback$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "VideoQA";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str2, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                String str2;
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                if (result instanceof C502410JgK) {
                    CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                    if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                        Aweme aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme;
                        VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
                        QuestionInfoModel questionInfoModel = videoPublishEditModel2.questionInfoModel;
                        if (questionInfoModel != null && !questionInfoModel.isReply()) {
                            List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
                            if (interactStickerStructs != null) {
                                Iterator<T> it = interactStickerStructs.iterator();
                                while (it.hasNext()) {
                                    QuestionStickerStruct questionStickerStruct = ((InteractStickerStruct) it.next()).questionInfo;
                                    if (questionStickerStruct != null) {
                                        str2 = questionStickerStruct.questionId;
                                    } else {
                                        str2 = null;
                                    }
                                    questionInfoModel.setQuestionId(String.valueOf(str2));
                                }
                            }
                            IVideoQAService iVideoQAService = C550590Lbq.LIZ;
                            String shootEnterFrom = videoPublishEditModel2.getEditReportModel().getShootEnterFrom();
                            Intrinsics.checkNotNull(aweme);
                            iVideoQAService.LIZJ(shootEnterFrom, questionInfoModel, aweme);
                        }
                    }
                }
            }
        }, str);
    }

    @Override // X.InterfaceC744470T2c
    public final boolean LJJJIL(VideoPublishEditModel editModel, IFamiliarToolsServiceProxy familiarToolsService) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(familiarToolsService, "familiarToolsService");
        editModel.duration.longValue();
        return C0TQX.LIZJ(editModel, familiarToolsService);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIIIZ(BaseShortVideoContext baseShortVideoContext, String str) {
        C2036307ra.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", 1)));
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.publishcallback.H5PublishCallback$addH5PublishCallback$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "EcommerceListH5";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str2, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str2, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                if (result instanceof C502410JgK) {
                    C2036307ra.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("success", Boolean.TRUE), TuplesKt.to("state", 2)));
                } else {
                    C2036307ra.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("success", Boolean.FALSE), TuplesKt.to("state", 2)));
                }
            }
        }, str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:0|2|(8:4|(2:6|(1:14)(1:10))(1:15)|11|(2:303|16)|19|(1:21)|22|(2:301|24))|27|(21:(0)|133|313|134|(6:136|(4:139|(2:144|352)(1:351)|143|137)|350|145|(2:148|146)|353)|149|(2:151|154)|155|(5:157|(1:176)(1:163)|164|(1:175)(1:170)|171)|172|(7:174|305|177|(4:180|(3:355|182|358)(1:357)|356|178)|354|183|186)|187|(7:189|307|190|(4:193|(3:360|195|363)(1:362)|361|191)|359|196|199)|200|(5:210|(1:221)(1:216)|217|(2:220|218)|364)|222|(2:311|228)|231|(14:235|(4:238|(2:240|366)(2:242|367)|241|236)|365|243|(4:246|(2:248|(1:369)(2:251|370))(0)|250|244)|368|252|(4:255|(2:257|372)(2:259|373)|258|253)|371|260|(5:263|(1:265)|(1:377)(2:269|375)|270|261)|374|271|(1:273))|274|(1:387)(4:278|(2:279|(2:281|(2:385|382)(2:381|287))(1:378))|288|(7:290|309|291|(1:295)|296|299|300)(1:388)))(9:33|(3:37|(2:40|38)|315)|41|(9:44|(1:46)|47|(6:50|(1:52)|53|(3:320|55|323)(1:322)|321|48)|319|56|(2:58|317)(1:318)|59|42)|316|60|(5:62|(4:65|(3:325|67|328)(1:327)|326|63)|324|68|(4:70|(8:73|(1:75)|76|(5:78|(1:80)|81|(4:84|(1:339)(7:335|90|(1:92)(1:98)|93|(1:95)(1:97)|96|340)|336|82)|332)|99|(2:101|330)(1:331)|102|71)|329|103))|104|(10:106|(4:109|(2:111|342)(1:343)|112|107)|341|113|(4:116|(3:345|118|348)(1:347)|346|114)|344|119|(2:122|120)|349|125))|126|(1:132)|133|313|134|(0)|149|(0)|155|(0)|172|(0)|187|(0)|200|(6:202|204|206|208|210|(5:212|221|217|(1:218)|364)(0))|222|(4:224|226|311|228)|231|(15:233|235|(1:236)|365|243|(1:244)|368|252|(1:253)|371|260|(1:261)|374|271|(0))|274|(2:276|387)(1:386)) */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x03c0, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03c1, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, "c.s.a.u.aw.st.tex.tex5", "avoistite", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(X.C418520GMl.LIZIZ, r10.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x037a A[Catch: JSONException -> 0x03c0, TryCatch #6 {JSONException -> 0x03c0, blocks: (B:134:0x036c, B:136:0x037a, B:137:0x0383, B:139:0x0389, B:141:0x0393, B:143:0x039b, B:144:0x039f, B:145:0x03a4, B:146:0x03a8, B:148:0x03ae, B:149:0x03b6, B:151:0x03bc), top: B:313:0x036c }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03bc A[Catch: JSONException -> 0x03c0, TRY_LEAVE, TryCatch #6 {JSONException -> 0x03c0, blocks: (B:134:0x036c, B:136:0x037a, B:137:0x0383, B:139:0x0389, B:141:0x0393, B:143:0x039b, B:144:0x039f, B:145:0x03a4, B:146:0x03a8, B:148:0x03ae, B:149:0x03b6, B:151:0x03bc), top: B:313:0x036c }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0509 A[LOOP:13: B:218:0x0503->B:220:0x0509, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0648  */
    @Override // X.InterfaceC744470T2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r26, org.json.JSONArray r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl.LJJIJIIJIL(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, org.json.JSONArray):void");
    }

    @Override // X.InterfaceC744470T2c
    public final AwemeDraft LJIIL(VideoPublishEditModel videoPublishEditModel, String sceneType, String from) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(from, "from");
        AwemeDraft awemeDraftLJ = C750130TNw.LJ(videoPublishEditModel, from);
        Intrinsics.checkNotNullExpressionValue(awemeDraftLJ, "convertToDraft(...)");
        return awemeDraftLJ;
    }

    @Override // X.InterfaceC744470T2c
    public final VideoPublishEditModel LJJJI(AwemeDraft draft, VideoPublishEditModel videoPublishEditModel, String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(draft, "draft");
        VideoPublishEditModel videoPublishEditModelLIZJ = C750130TNw.LIZJ(draft, videoPublishEditModel);
        Intrinsics.checkNotNullExpressionValue(videoPublishEditModelLIZJ, "convertFromDraft(...)");
        return videoPublishEditModelLIZJ;
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJJJLL(Activity activity, Intent intent, String from) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(from, "from");
        Lazy lazy = EnterOldEditPageMarker.LIZ;
        EnterOldEditPageMarker.LIZJ(from, new IllegalAccessException("startVideoEditActivityForResult"));
        VEVideoPublishEditActivity.g5(activity, intent);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIIIIZZ(List<Bitmap> bitmaps, float f, final Function1<? super RectF, Unit> callback) {
        Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final VEAlgorithm vEAlgorithm = new VEAlgorithm();
        VEBachCommonImageParam vEBachCommonImageParam = new VEBachCommonImageParam();
        vEBachCommonImageParam.bitmaps = (Bitmap[]) bitmaps.toArray(new Bitmap[0]);
        vEBachCommonImageParam.algorithmType = VEBachCommonImageType.VEBachAlgorithmTypeReframe;
        vEBachCommonImageParam.reframeRatio = f;
        vEAlgorithm.init(vEBachCommonImageParam);
        vEAlgorithm.setProcessListener(new InterfaceC1098730eaa(this, callback, jElapsedRealtime) { // from class: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl$execFrameAutoCut$1
            public final /* synthetic */ Function1<RectF, Unit> LIZIZ;
            public final /* synthetic */ long LIZJ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZIZ = callback;
                this.LIZJ = jElapsedRealtime;
            }

            @Override // X.InterfaceC1098730eaa
            public final void LIZ(float f2, boolean z) {
                VEBachCommonImageResult vEBachCommonImageResult;
                VEBachCommonImageResult.ReframeContent[] reframeContentArr;
                if (z) {
                    VEAlgorithmResult result = this.LIZ.getResult();
                    if ((result instanceof VEBachCommonImageResult) && (vEBachCommonImageResult = (VEBachCommonImageResult) result) != null && (reframeContentArr = vEBachCommonImageResult.reframeContents) != null) {
                        Function1<RectF, Unit> function1 = this.LIZIZ;
                        long j = this.LIZJ;
                        for (VEBachCommonImageResult.ReframeContent reframeContent : reframeContentArr) {
                            if (reframeContent.isValid) {
                                VERectF vERectF = reframeContent.box;
                                function1.invoke(new RectF(vERectF.fX, vERectF.fY, vERectF.fWidth, vERectF.fHeight));
                                CreativeMonitorExperiment.LJII("video_cover_ai_reframe_complete", new ALambdaS16S0000100_9(j, 4));
                            } else {
                                function1.invoke(new RectF(-1.0f, -1.0f, -1.0f, -1.0f));
                            }
                        }
                        this.LIZ.destroy();
                        return;
                    }
                    this.LIZ.destroy();
                }
            }
        });
        vEAlgorithm.setErrorListener(new InterfaceC1098740eab() { // from class: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl$execFrameAutoCut$2
            @Override // X.InterfaceC1098740eab
            public final void onError(final int i, final String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                final long j = jElapsedRealtime;
                CreativeMonitorExperiment.LJII("video_cover_ai_reframe_complete", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl$execFrameAutoCut$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("dur_ms", SystemClock.elapsedRealtime() - j);
                        creativeMobEvent.appendParam("error_code", i);
                        creativeMobEvent.appendParam("error_msg", msg);
                        return Unit.INSTANCE;
                    }
                });
                vEAlgorithm.destroy();
            }
        });
        vEAlgorithm.start();
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIILLIIL(AlsComponentBuilder builder, AbstractC2274651Dts parentScene, Function1 config) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(config, "config");
        AttachOption attachOption = AttachOption.LAZY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(EditStickerComponentV2.class.getName());
        sb.append(" api ");
        sb.append(EditStickerViewModelV2.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, EditStickerViewModelV2.class, EditStickerComponentV2.class, new ALambdaS13S0401000_17(new C0GW1(), builder, parentScene, R.id.wwh, config, 0));
    }

    @Override // X.InterfaceC744470T2c
    public final void LJFF(C712410RqG editorPro, Context context, VideoPublishEditModel model, AbstractMap map) {
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(map, "map");
        SubtitleExtentionsKt.LJI(editorPro, context, model, map);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIIJ(Context context, String publishId, final VideoPublishEditModel videoPublishEditModel, InterfaceC765180TtB service) throws JSONException {
        final GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(service, "service");
        InterfaceC765180TtB APPLICATION_SERVICE = C2317371Fga.LIZJ;
        Intrinsics.checkNotNullExpressionValue(APPLICATION_SERVICE, "APPLICATION_SERVICE");
        final boolean zHasHashTagSticker = videoPublishEditModel.hasHashTagSticker(context.getResources().getString(R.string.__res_0x7f1137e7));
        if (videoPublishEditModel.hasGrootSticker() || (grootModelResultStruct = videoPublishEditModel.grootModelResultStructFromSmartScan) == null) {
            grootModelResultStruct = videoPublishEditModel.grootStickerModel.getGrootModelResultStruct();
        }
        final C20786516Fo c20786516Fo = (C20786516Fo) APPLICATION_SERVICE;
        c20786516Fo.LJI(videoPublishEditModel.grootStickerModel.getReactId(), "publish_begin", videoPublishEditModel.grootStickerModel.getCurCoverPath(), null, zHasHashTagSticker, null);
        C1G59.LJIILIIL(C0GHI.LIZIZ, "groot publish state publish_begin");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.publishcallback.GrootPublishCallback$addGrootCallback$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "Groot";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                if (result instanceof C502410JgK) {
                    C1G59.LJIILIIL(C0GHI.LIZIZ, "groot publish state publish_success");
                    ((C20786516Fo) c20786516Fo).LJI(videoPublishEditModel.grootStickerModel.getReactId(), "publish_success", "", grootModelResultStruct, zHasHashTagSticker, ((C502410JgK) result).LIZ);
                    return;
                }
                if (!(result instanceof C520050KKy)) {
                    return;
                }
                C1G59.LJIILIIL(C0GHI.LIZIZ, "groot publish state publish_failed");
                ((C20786516Fo) c20786516Fo).LJI(videoPublishEditModel.grootStickerModel.getReactId(), "publish_failed", "", null, zHasHashTagSticker, null);
            }
        }, publishId);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0102  */
    @Override // X.InterfaceC744470T2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.content.Context r17, java.lang.String r18, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r19, X.InterfaceC765180TtB r20) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl.LIZLLL(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, X.0TtB):void");
    }

    @Override // X.InterfaceC744470T2c
    public final void LJIJJLI(int i, VideoPublishEditModel model, VEUtils.VEVideoFileInfo vEVideoFileInfo, String str, C0SFV c0sfv) {
        Intrinsics.checkNotNullParameter(model, "model");
        VideoEditPageMobHelper.LJJLIIIJLJLI(i, model, null, vEVideoFileInfo, str, c0sfv);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIII(int i, InterfaceC744940T3x provider, Intent intent, VEUtils.VEVideoFileInfo vEVideoFileInfo, String str) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        VideoEditPageMobHelper.LJJLIIIJLLLLLLLZ(i, provider, intent, vEVideoFileInfo, str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744470T2c
    public final ImagesProgressBarScene LJJJJL(final AlsComponentBuilder alsComponentBuilder, final AbstractC2274651Dts parentScene, final boolean z, final boolean z2, VideoPublishEditModel videoPublishEditModel) {
        final int i = R.id.ojy;
        Intrinsics.checkNotNullParameter(alsComponentBuilder, "alsComponentBuilder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ImagesEditSwitchComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC721410SBk.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, InterfaceC721410SBk.class, ImagesEditSwitchComponent.class, new ALambdaS240S0300000_17(new C0GW1(), alsComponentBuilder, videoPublishEditModel, 20));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register component ");
        sb2.append(C721440SBn.class.getName());
        sb2.append(" api ");
        sb2.append(ImagesProgressBarViewModel.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        final C0GW1 c0gw1 = new C0GW1();
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, ImagesProgressBarViewModel.class, C721440SBn.class, new Function1<ObjectContainer, C721440SBn>() { // from class: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl$addImagesProgressBarComponent$lambda$3$$inlined$component$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0SBn] */
            /* JADX WARN: Type inference failed for: r3v2, types: [X.0SBn, com.bytedance.als.LogicComponent] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C721440SBn invoke(ObjectContainer objectContainer) {
                ObjectContainer it = objectContainer;
                Intrinsics.checkNotNullParameter(it, "it");
                long jUptimeMillis = SystemClock.uptimeMillis();
                objectRef.element = new C721440SBn(i, it, parentScene, z, z2);
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                ?? r3 = (LogicComponent) t2;
                alsComponentBuilder.getClass();
                AlsComponentBuilder.LIZ(r3, jUptimeMillis);
                return r3;
            }
        });
        C721440SBn c721440SBn = (C721440SBn) objectRef.element;
        if (c721440SBn != null) {
            return c721440SBn.D0();
        }
        return null;
    }

    public static final void LJJLIIIJ(Function2<? super Boolean, ? super RecommendCoverBean, Unit> function2, String str, Ref.IntRef intRef, boolean z, RecommendCoverBean recommendCoverBean, RecommendCoverLocalMobBean recommendCoverLocalMobBean) {
        function2.invoke(Boolean.valueOf(z), recommendCoverBean);
        ArrayList<String> arrayList = AICoverManager.LIZ;
        AICoverManager.LIZJ.put(str, Boolean.TRUE);
        EventBus.getDefault().post(new RecommendCoverTaskFinishEvent(str));
        if (recommendCoverLocalMobBean != null) {
            recommendCoverLocalMobBean.setFinalTime(System.currentTimeMillis());
            if (recommendCoverLocalMobBean.getExtractThumbTime() - recommendCoverLocalMobBean.getStartTime() < 0 && recommendCoverLocalMobBean.getExtractThumbErrorCode() == 0) {
                recommendCoverLocalMobBean.setExtractThumbErrorCode(-1);
            }
            if (recommendCoverLocalMobBean.getExtractOriginTime() - recommendCoverLocalMobBean.getExtractThumbTime() < 0 && recommendCoverLocalMobBean.getExtractOriginErrorCode() == 0) {
                recommendCoverLocalMobBean.setExtractOriginErrorCode(-1);
            }
            CreativeMonitorExperiment.LJII("ai_cover_recommend_finish", new ALambdaS491S0200000_18(recommendCoverLocalMobBean, intRef, 30));
        }
    }

    public static final void LJJLIIIJJI(Function2<? super Boolean, ? super RecommendCoverBean, Unit> function2, String str, Ref.IntRef intRef, boolean z, RecommendCoverBean recommendCoverBean, RecommendCoverMobBean recommendCoverMobBean) {
        function2.invoke(Boolean.valueOf(z), recommendCoverBean);
        ArrayList<String> arrayList = AICoverManager.LIZ;
        AICoverManager.LIZJ.put(str, Boolean.TRUE);
        EventBus.getDefault().post(new RecommendCoverTaskFinishEvent(str));
        if (recommendCoverMobBean != null) {
            recommendCoverMobBean.setFinalTime(System.currentTimeMillis());
            if (recommendCoverMobBean.getExtractTime() - recommendCoverMobBean.getStartTime() < 0 && recommendCoverMobBean.getExtractErrorCode() == 0) {
                recommendCoverMobBean.LIZJ = -1;
            }
            if (recommendCoverMobBean.getUploadTime() - recommendCoverMobBean.getExtractTime() < 0 && recommendCoverMobBean.getUploadErrorCode() == 0) {
                recommendCoverMobBean.setUploadErrorCode(-1);
            }
            if (recommendCoverMobBean.getRequestTime() - recommendCoverMobBean.getUploadTime() < 0 && recommendCoverMobBean.getRequestErrorCode() == 0) {
                recommendCoverMobBean.setRequestErrorCode(-1);
            }
            CreativeMonitorExperiment.LJII("ai_cover_recommend_finish", new ALambdaS491S0200000_18(recommendCoverMobBean, intRef, 31));
        }
    }

    public static void LJJJZ(List list, RecommendCoverBean recommendCoverBean, RecommendCoverLocalMobBean recommendCoverLocalMobBean, String str, AspectRatio aspectRatio, Function3 function3) {
        boolean z;
        List<RecommendCoverElementBean> coverList;
        RecommendCoverElementBean recommendCoverElementBean;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            VEBachCommonImageResult.ReframeContent reframeContent = (VEBachCommonImageResult.ReframeContent) obj;
            if (reframeContent.isValid && i >= 0 && (coverList = recommendCoverBean.getCoverList()) != null && i < coverList.size()) {
                List<RecommendCoverElementBean> coverList2 = recommendCoverBean.getCoverList();
                if (coverList2 != null && (recommendCoverElementBean = (RecommendCoverElementBean) CollectionsKt___CollectionsKt.getOrNull(coverList2, i)) != null) {
                    recommendCoverElementBean.setCropBox(new ArrayList());
                    recommendCoverElementBean.setRatioAspect(aspectRatio);
                    List<Float> cropBox = recommendCoverElementBean.getCropBox();
                    if (cropBox != null) {
                        cropBox.add(Float.valueOf(reframeContent.box.fX));
                        cropBox.add(Float.valueOf(reframeContent.box.fY));
                        VERectF vERectF = reframeContent.box;
                        cropBox.add(Float.valueOf(vERectF.fWidth + vERectF.fX));
                        VERectF vERectF2 = reframeContent.box;
                        cropBox.add(Float.valueOf(vERectF2.fY + vERectF2.fHeight));
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get crop index = ");
                sb.append(i);
                sb.append(" , x = ");
                sb.append(reframeContent.box.fX);
                sb.append(", y = ");
                sb.append(reframeContent.box.fY);
                sb.append(", w = ");
                sb.append(reframeContent.box.fWidth);
                sb.append(", h = ");
                sb.append(reframeContent.box.fHeight);
                StringBuilderCache.release(sb);
            }
            i = i2;
        }
        List<RecommendCoverElementBean> coverList3 = recommendCoverBean.getCoverList();
        if (coverList3 != null) {
            loop1: while (true) {
                z = true;
                for (RecommendCoverElementBean recommendCoverElementBean2 : coverList3) {
                    if (!z || !recommendCoverElementBean2.isValid()) {
                        z = false;
                    }
                }
            }
            if (!z) {
                recommendCoverLocalMobBean.setCropBoxErrorCode(1);
                function3.invoke(Boolean.FALSE, null, recommendCoverLocalMobBean);
                return;
            }
        }
        recommendCoverBean.setCreateId(str);
        AICoverManager.LIZIZ.put(str, recommendCoverBean);
        function3.invoke(Boolean.TRUE, recommendCoverBean, recommendCoverLocalMobBean);
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIJLIJ(long j, String videoId, EditMusicStruct musicStruct, EditOriginalAudioStruct editOriginalAudioStruct, int i, Function1<? super BaseResponse, Unit> onSuccess, Function1<? super Throwable, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(musicStruct, "musicStruct");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        C529290Kia.LIZ(j, videoId, musicStruct, editOriginalAudioStruct, i, onSuccess, onFailed);
    }

    public final void LJJL(final List<Bitmap> list, final int i, final int i2, final RecommendCoverBean recommendCoverBean, final RecommendCoverLocalMobBean recommendCoverLocalMobBean, final String str, final Function3<? super Boolean, ? super RecommendCoverBean, ? super RecommendCoverLocalMobBean, Unit> function3) {
        AspectRatio aspectRatio;
        final VEAlgorithm vEAlgorithm = new VEAlgorithm();
        VEBachCommonImageParam vEBachCommonImageParam = new VEBachCommonImageParam();
        vEBachCommonImageParam.bitmaps = (Bitmap[]) list.toArray(new Bitmap[0]);
        vEBachCommonImageParam.algorithmType = VEBachCommonImageType.VEBachAlgorithmTypeReframe;
        if (i > i2) {
            aspectRatio = AspectRatio.Ratio16_10.INSTANCE;
        } else {
            aspectRatio = AspectRatio.Ratio3_4.INSTANCE;
        }
        vEBachCommonImageParam.reframeRatio = aspectRatio.getValue();
        vEAlgorithm.init(vEBachCommonImageParam);
        vEAlgorithm.setProcessListener(new InterfaceC1098730eaa(vEAlgorithm, this, recommendCoverBean, str, function3, i, i2, list) { // from class: X.0Tp4
            public final /* synthetic */ VEAlgorithm LIZIZ;
            public final /* synthetic */ RecommendCoverBean LIZJ;
            public final /* synthetic */ String LIZLLL;
            public final /* synthetic */ Function3<Boolean, RecommendCoverBean, RecommendCoverLocalMobBean, Unit> LJ;
            public final /* synthetic */ int LJFF;
            public final /* synthetic */ int LJI;
            public final /* synthetic */ List<Bitmap> LJII;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZJ = recommendCoverBean;
                this.LIZLLL = str;
                this.LJ = function3;
                this.LJFF = i;
                this.LJI = i2;
                this.LJII = list;
            }

            /* JADX WARN: Removed duplicated region for block: B:57:0x012e  */
            @Override // X.InterfaceC1098730eaa
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(float r19, boolean r20) {
                /*
                    Method dump skipped, instructions count: 354
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C762630Tp4.LIZ(float, boolean):void");
            }
        });
        vEAlgorithm.setErrorListener(new InterfaceC1098740eab() { // from class: X.0Tp7
            @Override // X.InterfaceC1098740eab
            public final void onError(int i3, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                recommendCoverLocalMobBean.setCropBoxErrorCode(1);
                function3.invoke(Boolean.FALSE, null, recommendCoverLocalMobBean);
                vEAlgorithm.destroy();
            }
        });
        vEAlgorithm.start();
    }

    public final void LJJLI(final List<String> list, final int i, final int i2, final RecommendCoverBean recommendCoverBean, final RecommendCoverLocalMobBean recommendCoverLocalMobBean, final String str, final Function3<? super Boolean, ? super RecommendCoverBean, ? super RecommendCoverLocalMobBean, Unit> function3) {
        final AspectRatio aspectRatio;
        final VEAlgorithm vEAlgorithm = new VEAlgorithm();
        VEBachCommonImageParam vEBachCommonImageParam = new VEBachCommonImageParam();
        vEBachCommonImageParam.algorithmType = VEBachCommonImageType.VEBachAlgorithmTypeReframe;
        if (i > i2) {
            aspectRatio = AspectRatio.Ratio16_10.INSTANCE;
        } else {
            aspectRatio = AspectRatio.Ratio3_4.INSTANCE;
        }
        vEBachCommonImageParam.reframeRatio = aspectRatio.getValue();
        vEAlgorithm.init(vEBachCommonImageParam);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ArrayList arrayList = new ArrayList();
        final int i3 = 0;
        for (String str2 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str3 = str2;
            if (booleanRef.element) {
                return;
            }
            vEBachCommonImageParam.path = str3;
            vEAlgorithm.updateParams(vEBachCommonImageParam);
            vEAlgorithm.setProcessListener(new InterfaceC1098730eaa(i3, list, recommendCoverLocalMobBean, vEAlgorithm, this, arrayList, i, i2, recommendCoverBean, str, aspectRatio, function3, booleanRef) { // from class: X.0Tp5
                public final /* synthetic */ int LIZ;
                public final /* synthetic */ List<String> LIZIZ;
                public final /* synthetic */ RecommendCoverLocalMobBean LIZJ;
                public final /* synthetic */ VEAlgorithm LIZLLL;
                public final /* synthetic */ CreativeEditServiceImpl LJ;
                public final /* synthetic */ List<VEBachCommonImageResult.ReframeContent> LJFF;
                public final /* synthetic */ RecommendCoverBean LJI;
                public final /* synthetic */ String LJII;
                public final /* synthetic */ AspectRatio LJIIIIZZ;
                public final /* synthetic */ Function3<Boolean, RecommendCoverBean, RecommendCoverLocalMobBean, Unit> LJIIIZ;
                public final /* synthetic */ Ref.BooleanRef LJIIJ;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LJI = recommendCoverBean;
                    this.LJII = str;
                    this.LJIIIIZZ = aspectRatio;
                    this.LJIIIZ = function3;
                    this.LJIIJ = booleanRef;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1098730eaa
                public final void LIZ(float f, boolean z) {
                    VEBachCommonImageResult vEBachCommonImageResult;
                    VEBachCommonImageResult.ReframeContent[] reframeContentArr;
                    Object objFirstOrNull;
                    if (z) {
                        if (this.LIZ == this.LIZIZ.size() - 1) {
                            this.LIZJ.setCropBoxTime(System.currentTimeMillis());
                        }
                        VEAlgorithmResult result = this.LIZLLL.getResult();
                        if ((result instanceof VEBachCommonImageResult) && (vEBachCommonImageResult = (VEBachCommonImageResult) result) != null && (reframeContentArr = vEBachCommonImageResult.reframeContents) != null && (objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(reframeContentArr)) != null) {
                            List<VEBachCommonImageResult.ReframeContent> list2 = this.LJFF;
                            int i5 = this.LIZ;
                            List<String> list3 = this.LIZIZ;
                            VEAlgorithm vEAlgorithm2 = this.LIZLLL;
                            CreativeEditServiceImpl creativeEditServiceImpl = this.LJ;
                            RecommendCoverBean recommendCoverBean2 = this.LJI;
                            RecommendCoverLocalMobBean recommendCoverLocalMobBean2 = this.LIZJ;
                            String str4 = this.LJII;
                            AspectRatio aspectRatio2 = this.LJIIIIZZ;
                            Function3<Boolean, RecommendCoverBean, RecommendCoverLocalMobBean, Unit> function32 = this.LJIIIZ;
                            synchronized (list2) {
                                list2.add(objFirstOrNull);
                                if (i5 == list3.size() - 1) {
                                    vEAlgorithm2.destroy();
                                    creativeEditServiceImpl.getClass();
                                    CreativeEditServiceImpl.LJJJZ(list2, recommendCoverBean2, recommendCoverLocalMobBean2, str4, aspectRatio2, function32);
                                }
                            }
                            return;
                        }
                        Ref.BooleanRef booleanRef2 = this.LJIIJ;
                        VEAlgorithm vEAlgorithm3 = this.LIZLLL;
                        RecommendCoverLocalMobBean recommendCoverLocalMobBean3 = this.LIZJ;
                        Function3<Boolean, RecommendCoverBean, RecommendCoverLocalMobBean, Unit> function33 = this.LJIIIZ;
                        booleanRef2.element = true;
                        vEAlgorithm3.destroy();
                        recommendCoverLocalMobBean3.setCropBoxErrorCode(1);
                        function33.invoke(Boolean.FALSE, null, recommendCoverLocalMobBean3);
                    }
                }
            });
            vEAlgorithm.setErrorListener(new InterfaceC1098740eab() { // from class: X.0Tp6
                @Override // X.InterfaceC1098740eab
                public final void onError(int i5, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    booleanRef.element = true;
                    vEAlgorithm.destroy();
                    recommendCoverLocalMobBean.setCropBoxErrorCode(1);
                    function3.invoke(Boolean.FALSE, null, recommendCoverLocalMobBean);
                }
            });
            vEAlgorithm.start();
            i3 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x043c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044c  */
    /* JADX WARN: Type inference failed for: r8v7, types: [X.0TpC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLIIIJILLIZJL(com.bytedance.ies.nle.editor_jni.INLEMediaSession r34, int r35, int r36, int r37, java.lang.String r38, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean, kotlin.Unit> r39, kotlin.coroutines.Continuation<? super kotlin.Unit> r40) {
        /*
            Method dump skipped, instructions count: 1130
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl.LJJLIIIJILLIZJL(com.bytedance.ies.nle.editor_jni.INLEMediaSession, int, int, int, java.lang.String, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC744470T2c
    public final void LJJIIZI(INLEMediaSession session, LifecycleOwner owner, int i, int i2, int i3, String createId, Function0<Unit> destroyVE, Function2<? super Boolean, ? super RecommendCoverBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(createId, "createId");
        Intrinsics.checkNotNullParameter(destroyVE, "destroyVE");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(owner), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CreativeEditServiceImpl$requestCoverRecommend2$1(this, session, i, i2, i3, createId, destroyVE, callback, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0349  */
    /* JADX WARN: Type inference failed for: r3v114, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [T, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLIIIIJ(com.bytedance.ies.nle.editor_jni.INLEMediaSession r43, int r44, int r45, int r46, java.lang.String r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean, kotlin.Unit> r49, kotlinx.coroutines.CoroutineScope r50, kotlin.coroutines.Continuation<? super kotlin.Unit> r51) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl.LJJLIIIIJ(com.bytedance.ies.nle.editor_jni.INLEMediaSession, int, int, int, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC744470T2c
    public final OriginTextSyntheticTask LJIILJJIL(String creationId, C0SZY dispatcher, C502030Jfi callbackUnion, VideoPublishEditModel model, ImageEditBean imageEditBean, int i, TransmitHandler transmitHandler, Object lock, List syntheticImageList, List semaList, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(callbackUnion, "callbackUnion");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(syntheticImageList, "syntheticImageList");
        Intrinsics.checkNotNullParameter(semaList, "semaList");
        return new OriginTextSyntheticTask(creationId, dispatcher, callbackUnion, model, imageEditBean, i, lock, syntheticImageList, semaList, i2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLIIIJJIZ(java.util.ArrayList<java.lang.Long> r31, X.C762680Tp9 r32, com.bytedance.ies.nle.editor_jni.INLEMediaSession r33, int r34, int r35, int r36, int r37, kotlinx.coroutines.CoroutineScope r38, java.lang.String r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverLocalMobBean r41, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean, ? super com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverLocalMobBean, kotlin.Unit> r42, kotlin.coroutines.Continuation<? super kotlin.Unit> r43) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl.LJJLIIIJJIZ(java.util.ArrayList, X.0Tp9, com.bytedance.ies.nle.editor_jni.INLEMediaSession, int, int, int, int, kotlinx.coroutines.CoroutineScope, java.lang.String, kotlin.jvm.functions.Function0, com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverLocalMobBean, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
