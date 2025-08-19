package kotlin.jvm.internal;

import X.AbstractC1371610lgi;
import X.AbstractC2274651Dts;
import X.AbstractC693060R0j;
import X.C01QL;
import X.C0M99;
import X.C0MDT;
import X.C1023170cci;
import X.C1357370lJk;
import X.C1365660lX7;
import X.C1368260lbJ;
import X.C1369810ldo;
import X.C1370670lfC;
import X.C1371380lgL;
import X.C1371480lgV;
import X.C1371500lgX;
import X.C1371550lgc;
import X.C1371560lgd;
import X.C1372480li7;
import X.C1375920lnf;
import X.C1375960lnj;
import X.C1378250lrQ;
import X.C1378270lrS;
import X.C1378500lrp;
import X.C1378980lsb;
import X.C1379460ltN;
import X.C1381250lwG;
import X.C1382280lxv;
import X.C1382370ly4;
import X.C1382380ly5;
import X.C1382410ly8;
import X.C1382510lyI;
import X.C1382520lyJ;
import X.C1383010lz6;
import X.C1384460m1R;
import X.C1384900m29;
import X.C1390050mAS;
import X.C1392790mEs;
import X.C1393080mFL;
import X.C1393100mFN;
import X.C1393120mFP;
import X.C1393230mFa;
import X.C1393310mFi;
import X.C1393340mFl;
import X.C1393660mGH;
import X.C1396120mKF;
import X.C1401370mSi;
import X.C1402410mUO;
import X.C1402430mUQ;
import X.C1476405jT;
import X.C1771950w6Q;
import X.C19315810an;
import X.C1G59;
import X.C2182241ALz;
import X.C2182511ANa;
import X.C3126012z;
import X.C501180JeL;
import X.C528780Khl;
import X.C693630R2o;
import X.C705340Rer;
import X.C739500Ssr;
import X.C765800TuB;
import X.C915603bD;
import X.C948403gV;
import X.InterfaceC1360780lPF;
import X.InterfaceC1366660lYj;
import X.InterfaceC1370190leQ;
import X.InterfaceC1372970liu;
import X.InterfaceC1375510ln0;
import X.InterfaceC1382320lxz;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386830m5G;
import X.InterfaceC1387110m5i;
import X.InterfaceC1393130mFQ;
import X.InterfaceC1393240mFb;
import X.InterfaceC1393520mG3;
import X.InterfaceC1393770mGS;
import X.InterfaceC1396280mKV;
import X.InterfaceC567940M9d;
import X.InterfaceC568000M9j;
import X.InterfaceC720000S5z;
import Y.ACListenerS29S0300000_29;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import cn.everphohto.template_base.textedit.controller.PlayerTextEditController;
import cn.everphohto.template_base.textedit.view.PlayerTextEditExtraView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectFolderListView;
import com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView;
import com.bytedance.creativex.recorder.filter.panel.RecordFilterPanelScene;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserCardView;
import com.ss.android.ugc.aweme.bigcard.pagerview.RecommendUserLargeCardView;
import com.ss.android.ugc.aweme.brush.BaseBrushUIComponent;
import com.ss.android.ugc.aweme.brush.BrushMobHelpKt;
import com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter;
import com.ss.android.ugc.aweme.closefriends.moment.presenter.NotSeeHimPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentReverseFriendGaussianBlurPresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterListView;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterView;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterViewAndBoxCombiner;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment;
import com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupWordInputView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.EcAssetPreviewViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.EcAssetPreviewScene;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListScene;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.rectitle.RecTitleScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.textcorrection.ContentCorrectionMobUtils;
import com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorContentCorrectionManager;
import com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorItem;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene;
import com.ss.android.ugc.aweme.template.text.TemplateTextLayerEditScene;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyPanel;
import com.ss.android.ugc.aweme.tools.beauty.views.ComposerBeautyViewImpl;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStatus;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransConnectScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$insertDescWrapList$1;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$updateCompleteUI$2;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransLoadingLayout;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransMainScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransMainScene$showTryAgainLaterDialog$1;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.CornerState;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EraseMobUtils;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.gamora.editor.beauty.bean.EditPageBeautyInfo;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyScene;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyViewModel;
import com.ss.android.ugc.gamora.editor.cutsame.scene.CutSameRootScene;
import com.ss.android.ugc.gamora.editor.filter.core.EditFilterScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.android.ugc.gamora.editor.streamedit.StreamEditScene;
import com.ss.android.ugc.gamora.editor.text.content.TextContentScene;
import com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper;
import com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene;
import com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene;
import com.ss.android.ugc.tools.infosticker.view.internal.IInfoStickerRequestEventViewModel$InfoStickerRequestEventType;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import dmt.av.video.editorfactory.VEVideoEditor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class ALambdaS966S0100000_29 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(C1357370lJk c1357370lJk, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1357370lJk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(C1365660lX7 c1365660lX7, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1365660lX7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(C1369810ldo c1369810ldo, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1369810ldo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(C1372480li7 c1372480li7, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1372480li7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(PlayerTextEditController playerTextEditController, int i) {
        super(2);
        this.$t = i;
        this.l0 = playerTextEditController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS966S0100000_29(BaseMediaSelectFolderListView baseMediaSelectFolderListView, BaseMediaSelectFolderListView<Object> baseMediaSelectFolderListView2) {
        super(2);
        this.$t = baseMediaSelectFolderListView2;
        this.l0 = baseMediaSelectFolderListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(MaterialSelectView materialSelectView, int i) {
        super(2);
        this.$t = i;
        this.l0 = materialSelectView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(RecordFilterPanelScene recordFilterPanelScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = recordFilterPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(MateSingleUserCardView mateSingleUserCardView, int i) {
        super(2);
        this.$t = i;
        this.l0 = mateSingleUserCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(RecommendUserLargeCardView recommendUserLargeCardView, int i) {
        super(2);
        this.$t = i;
        this.l0 = recommendUserLargeCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(BaseBrushUIComponent baseBrushUIComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseBrushUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(CloseFriendsMomentPhotosPresenter closeFriendsMomentPhotosPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = closeFriendsMomentPhotosPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(MomentReverseFriendGaussianBlurPresenter momentReverseFriendGaussianBlurPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = momentReverseFriendGaussianBlurPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(FilterListView filterListView, int i) {
        super(2);
        this.$t = i;
        this.l0 = filterListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(F2fGroupWordInputView f2fGroupWordInputView, int i) {
        super(2);
        this.$t = i;
        this.l0 = f2fGroupWordInputView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(EcAssetListScene ecAssetListScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = ecAssetListScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(MemoriesListScene memoriesListScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = memoriesListScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(EditEffectScene editEffectScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editEffectScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(NewTextStyleScene newTextStyleScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = newTextStyleScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(RecTitleScene recTitleScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = recTitleScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(EditorContentCorrectionManager editorContentCorrectionManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = editorContentCorrectionManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(SlideSlipBottomStickerScene slideSlipBottomStickerScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = slideSlipBottomStickerScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(TemplateTextLayerEditScene templateTextLayerEditScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = templateTextLayerEditScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(ComposerBeautyViewImpl composerBeautyViewImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = composerBeautyViewImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(DraftTransConnectScene draftTransConnectScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftTransConnectScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(DraftTransDoingScene draftTransDoingScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftTransDoingScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(DraftTransEnsureScene draftTransEnsureScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftTransEnsureScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(DraftTransMainScene draftTransMainScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftTransMainScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(NewCoverTextRootScene newCoverTextRootScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = newCoverTextRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(CoverTextRootComponent coverTextRootComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = coverTextRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(EditEraseComponent editEraseComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = editEraseComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(StickerPanelUIComponent stickerPanelUIComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = stickerPanelUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(NewInfiniSubtitleScene newInfiniSubtitleScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = newInfiniSubtitleScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(EditBeautyScene editBeautyScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editBeautyScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(CutSameRootScene cutSameRootScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = cutSameRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(EditFilterScene editFilterScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editFilterScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(StreamEditScene streamEditScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = streamEditScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(TextContentScene textContentScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = textContentScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(KeyBoardToolbarScene keyBoardToolbarScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = keyBoardToolbarScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(StoryEditBottomBarScene storyEditBottomBarScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = storyEditBottomBarScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS966S0100000_29(Function1 function1, Function1<? super Boolean, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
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
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(EditStickerPanelScene editStickerPanelScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editStickerPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene editStickerPanelScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = editStickerPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(EcAssetPreviewScene ecAssetPreviewScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = ecAssetPreviewScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(C2182241ALz c2182241ALz, int i) {
        super(2);
        this.$t = i;
        this.l0 = c2182241ALz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(DraftTransQRCodeScene draftTransQRCodeScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftTransQRCodeScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(InternalBeautyListView internalBeautyListView, int i) {
        super(2);
        this.$t = i;
        this.l0 = internalBeautyListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(C1392790mEs c1392790mEs, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1392790mEs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS966S0100000_29(F2fGroupCreateFragment f2fGroupCreateFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = f2fGroupCreateFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = C1771950w6Q.LIZ;
        C1771950w6Q.LIZJ(System.currentTimeMillis(), (String) obj2, zBooleanValue);
        ((Function1) aLambdaS966S0100000_29.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Map) obj2, "<unused var>");
        ((C1372480li7) aLambdaS966S0100000_29.l0).LJIIZILJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        FilterBean data = (FilterBean) obj;
        FilterState state = (FilterState) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        FilterListView filterListView = (FilterListView) aLambdaS966S0100000_29.l0;
        Function2<? super FilterBean, ? super FilterState, Unit> function2 = filterListView.LJIILL;
        if (function2 == null) {
            filterListView.LJIIIZ(data, state);
        } else {
            function2.invoke(data, state);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        Function2<String, Integer, Unit> onPasswordInputCompleteListener;
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (str != null && (onPasswordInputCompleteListener = ((F2fGroupWordInputView) aLambdaS966S0100000_29.l0).getOnPasswordInputCompleteListener()) != null) {
            onPasswordInputCompleteListener.invoke(str, Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C705340Rer it = (C705340Rer) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EditEffectScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().LJJLIIIIJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((SlideSlipBottomStickerScene) aLambdaS966S0100000_29.l0).a.d((String) obj, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((SlideSlipBottomStickerScene) aLambdaS966S0100000_29.l0).a.LLJILJILJ((String) obj, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        C0M99 materialSource = (C0M99) obj;
        Intrinsics.checkNotNullParameter(materialSource, "materialSource");
        Intrinsics.checkNotNullParameter((Function1) obj2, "<unused var>");
        InterfaceC1360780lPF<InterfaceC568000M9j> interfaceC1360780lPFLIZLLL = ((MaterialSelectView) aLambdaS966S0100000_29.l0).LIZLLL(materialSource.LIZ());
        interfaceC1360780lPFLIZLLL.loadData();
        return interfaceC1360780lPFLIZLLL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        ComposerBeauty composerBeauty = (ComposerBeauty) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        ((InternalBeautyListView) aLambdaS966S0100000_29.l0).LJIJI(composerBeauty);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransConnectScene) aLambdaS966S0100000_29.l0).LLJJJIL();
        ((DraftTransConnectScene) aLambdaS966S0100000_29.l0).LLJJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransConnectScene) aLambdaS966S0100000_29.l0).LLJJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransConnectScene) aLambdaS966S0100000_29.l0).LLJJJIL();
        ((DraftTransConnectScene) aLambdaS966S0100000_29.l0).LLJJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransConnectScene) aLambdaS966S0100000_29.l0).LLJJJIL();
        ((DraftTransConnectScene) aLambdaS966S0100000_29.l0).LLJJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        ((DraftTransEnsureScene) aLambdaS966S0100000_29.l0).LLJJJIL(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransQRCodeScene) aLambdaS966S0100000_29.l0).LLJLIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransQRCodeScene) aLambdaS966S0100000_29.l0).LLJLIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransQRCodeScene) aLambdaS966S0100000_29.l0).LLJLIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Bitmap it = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransQRCodeScene) aLambdaS966S0100000_29.l0).LLJLIL(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransQRCodeScene) aLambdaS966S0100000_29.l0).LLJLIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransQRCodeScene) aLambdaS966S0100000_29.l0).LLJLIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransQRCodeScene) aLambdaS966S0100000_29.l0).LLJLIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String msg = (String) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((CoverTextRootComponent) aLambdaS966S0100000_29.l0).s0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String tabName = (String) obj;
        String type = (String) obj2;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(type, "type");
        ((StickerPanelUIComponent) aLambdaS966S0100000_29.l0).s0().A81(tabName, type, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String tabName = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        ((StickerPanelUIComponent) aLambdaS966S0100000_29.l0).s0().Y30(iIntValue, tabName);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        ((NewInfiniSubtitleScene) aLambdaS966S0100000_29.l0).LLLLIL(iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((EditFilterScene) aLambdaS966S0100000_29.l0).LLJJJ().LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> it = (Map) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EditFilterScene) aLambdaS966S0100000_29.l0).LLJJJ().LJIILIIL(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        C1023170cci it = (C1023170cci) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).LLJLIL(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        Map<Integer, View> it = (Map) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        StoryEditBottomBarScene storyEditBottomBarScene = (StoryEditBottomBarScene) aLambdaS966S0100000_29.l0;
        storyEditBottomBarScene.V = it;
        storyEditBottomBarScene.LLLLIILL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        View it = (View) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        StoryEditBottomBarScene storyEditBottomBarScene = (StoryEditBottomBarScene) aLambdaS966S0100000_29.l0;
        storyEditBottomBarScene.W = it;
        storyEditBottomBarScene.LLLLIILL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        IInfoStickerRequestEventViewModel$InfoStickerRequestEventType type = (IInfoStickerRequestEventViewModel$InfoStickerRequestEventType) obj;
        Intrinsics.checkNotNullParameter(type, "type");
        ((C1357370lJk) aLambdaS966S0100000_29.l0).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj;
        ImageInfo imageInfo = (ImageInfo) obj2;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (imageInfo != null) {
            CloseFriendsMomentPhotosPresenter closeFriendsMomentPhotosPresenter = (CloseFriendsMomentPhotosPresenter) aLambdaS966S0100000_29.l0;
            View view = closeFriendsMomentPhotosPresenter.o;
            if (view != null) {
                view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
            closeFriendsMomentPhotosPresenter.q = true;
            SmartImageView smartImageView = closeFriendsMomentPhotosPresenter.p;
            if (smartImageView != null && smartImageView.getLocalVisibleRect(new Rect())) {
                closeFriendsMomentPhotosPresenter.Y("imageLoad", closeFriendsMomentPhotosPresenter.x);
                closeFriendsMomentPhotosPresenter.x = false;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String uid;
        C1401370mSi c1401370mSi;
        MutableLiveData<String> mutableLiveData;
        User user = (User) obj;
        ((Number) obj2).intValue();
        if (user != null && (uid = user.getUid()) != null && (c1401370mSi = ((MomentReverseFriendGaussianBlurPresenter) aLambdaS966S0100000_29.l0).p) != null && (mutableLiveData = c1401370mSi.c) != null) {
            mutableLiveData.setValue(uid);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        ConstraintLayout constraintLayout;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        if (!zBooleanValue) {
            ConstraintLayout constraintLayout2 = ((EcAssetListScene) aLambdaS966S0100000_29.l0).n;
            if (constraintLayout2 != null) {
                constraintLayout2.setImportantForAccessibility(1);
            }
        } else if (Build.VERSION.SDK_INT >= 26 && (constraintLayout = ((EcAssetListScene) aLambdaS966S0100000_29.l0).n) != null) {
            constraintLayout.setImportantForAccessibility(4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        BaseMediaSelectFolderListView baseMediaSelectFolderListView = (BaseMediaSelectFolderListView) aLambdaS966S0100000_29.l0;
        int iLJIIIIZZ = baseMediaSelectFolderListView.LJIIIIZZ(iIntValue);
        baseMediaSelectFolderListView.LJIILJJIL.onNext(TuplesKt.to(obj, Integer.valueOf(iLJIIIIZZ)));
        InterfaceC567940M9d<DATA> interfaceC567940M9d = baseMediaSelectFolderListView.LJIIJ;
        if (interfaceC567940M9d != 0) {
            interfaceC567940M9d.bz(TuplesKt.to(obj, Integer.valueOf(iLJIIIIZZ)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EcAssetPreviewScene) aLambdaS966S0100000_29.l0).c = false;
        C501180JeL.LIZ("EcAssetPreviewScene [previewStopEvent]");
        ((EcAssetPreviewScene) aLambdaS966S0100000_29.l0).LLJJL().b.setValue(null);
        ((EcAssetPreviewScene) aLambdaS966S0100000_29.l0).LLJJL().a.setValue(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediIntEvent it = (JediIntEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        C2182511ANa c2182511ANaLLJJIJIIJIL = ((EditEffectScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL();
        Integer numConsumeContent = it.consumeContent();
        Intrinsics.checkNotNull(numConsumeContent);
        ((LiveData) c2182511ANaLLJJIJIIJIL.LJJJJLI.f.getValue()).setValue(Integer.valueOf(numConsumeContent.intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        EffectTextViewModel effectTextViewModel;
        EffectTextManager effectTextManager;
        EffectTextViewModel effectTextViewModel2;
        int iIntValue = ((Number) obj).intValue();
        C1371380lgL c1371380lgL = (C1371380lgL) obj2;
        if (c1371380lgL != null && (effectTextManager = ((NewTextStyleScene) aLambdaS966S0100000_29.l0).a) != null && (effectTextViewModel2 = effectTextManager.c) != null) {
            effectTextViewModel2.Zk1(c1371380lgL);
        }
        EffectTextManager effectTextManager2 = ((NewTextStyleScene) aLambdaS966S0100000_29.l0).a;
        if (effectTextManager2 != null && (effectTextViewModel = effectTextManager2.c) != null) {
            effectTextViewModel.Yk1(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        ComposerBeauty beautyBean = (ComposerBeauty) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        Function2<? super ComposerBeauty, ? super Integer, Unit> function2 = ((C1369810ldo) aLambdaS966S0100000_29.l0).e;
        if (function2 != null) {
            function2.invoke(beautyBean, Integer.valueOf(iIntValue));
        }
        ((C1369810ldo) aLambdaS966S0100000_29.l0).LLLLL(beautyBean.getCategoryExtra().getCategoryId(), false);
        ((C1369810ldo) aLambdaS966S0100000_29.l0).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String categoryId = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Function2<? super String, ? super Boolean, Unit> function2 = ((C1369810ldo) aLambdaS966S0100000_29.l0).k;
        if (function2 != null) {
            function2.invoke(categoryId, Boolean.valueOf(zBooleanValue));
        }
        ((C1369810ldo) aLambdaS966S0100000_29.l0).LLLLL(categoryId, true);
        ((C1369810ldo) aLambdaS966S0100000_29.l0).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String categoryId = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Function3<? super String, ? super Boolean, ? super String, Unit> function3 = ((C1369810ldo) aLambdaS966S0100000_29.l0).f;
        if (function3 != null) {
            function3.invoke(categoryId, Boolean.valueOf(zBooleanValue), "user");
        }
        ((C1369810ldo) aLambdaS966S0100000_29.l0).LLLLLIL(zBooleanValue);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS860S0100000_29((C1369810ldo) aLambdaS966S0100000_29.l0, 767));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        ComposerBeauty composerBeauty = (ComposerBeauty) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(composerBeauty, "composerBeauty");
        InternalBeautyListView internalBeautyListView = (InternalBeautyListView) aLambdaS966S0100000_29.l0;
        C1393120mFP c1393120mFP = internalBeautyListView.LIZLLL;
        c1393120mFP.getClass();
        internalBeautyListView.LJIL(composerBeauty, c1393120mFP.LIZ.LJJJJLL(composerBeauty));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        Context context = (Context) obj;
        String s = (String) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(s, "s");
        Function2<Context, String, Unit> function2An = ((C1392790mEs) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().an();
        if (function2An != null) {
            function2An.invoke(context, s);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> data = (Map) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(data, "data");
        FilterView filterView = ((RecordFilterPanelScene) aLambdaS966S0100000_29.l0).g;
        if (filterView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterView");
            filterView = null;
        }
        filterView.LJIILIIL(data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransMainScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().g = true;
        ((DraftTransMainScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().f = true;
        DraftTransMainScene draftTransMainScene = (DraftTransMainScene) aLambdaS966S0100000_29.l0;
        C1382280lxv.LIZLLL(draftTransMainScene, (AbstractC693060R0j) draftTransMainScene.g.getValue(), R.animator.__res_0x7f02000c);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DraftTransMainScene draftTransMainScene = (DraftTransMainScene) aLambdaS966S0100000_29.l0;
        BuildersKt__Builders_commonKt.launch$default(draftTransMainScene.LLJJIJIIJIL().a, C0MDT.LIZ, null, new DraftTransMainScene$showTryAgainLaterDialog$1(draftTransMainScene, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        DraftTransLoadingLayout draftTransLoadingLayout = ((DraftTransMainScene) aLambdaS966S0100000_29.l0).h;
        if (draftTransLoadingLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingLayout");
            draftTransLoadingLayout = null;
        }
        draftTransLoadingLayout.setState(iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransMainScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().g = false;
        ((DraftTransMainScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().f = true;
        DraftTransMainScene draftTransMainScene = (DraftTransMainScene) aLambdaS966S0100000_29.l0;
        C1382280lxv.LIZJ(draftTransMainScene, (AbstractC693060R0j) draftTransMainScene.d.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransMainScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().g = true;
        ((DraftTransMainScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().f = true;
        DraftTransMainScene draftTransMainScene = (DraftTransMainScene) aLambdaS966S0100000_29.l0;
        C1382280lxv.LIZJ(draftTransMainScene, (AbstractC693060R0j) draftTransMainScene.e.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DraftTransQRCodeScene draftTransQRCodeScene = (DraftTransQRCodeScene) aLambdaS966S0100000_29.l0;
        draftTransQRCodeScene.LLJJJIL(0);
        View view = draftTransQRCodeScene.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMask");
            view = null;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f080b29);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((NewCoverTextRootScene) aLambdaS966S0100000_29.l0).getUiActions().LJII.invoke(null, Integer.valueOf(((Number) obj2).intValue()), null, null, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        FilterViewAndBoxCombiner filterViewAndBoxCombiner = ((RecordFilterPanelScene) aLambdaS966S0100000_29.l0).i;
        if (filterViewAndBoxCombiner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("combiner");
            filterViewAndBoxCombiner = null;
        }
        filterViewAndBoxCombiner.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        C1378500lrp c1378500lrp;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        AVMusic it = (AVMusic) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        CutSameRootScene cutSameRootScene = (CutSameRootScene) aLambdaS966S0100000_29.l0;
        C1378500lrp c1378500lrp2 = cutSameRootScene.f13819t;
        if (c1378500lrp2 != null) {
            c1378500lrp = new C1378500lrp(it, c1378500lrp2.LIZIZ, c1378500lrp2.LIZJ, c1378500lrp2.LIZLLL, 1.0f, c1378500lrp2.LJFF, c1378500lrp2.LJI, c1378500lrp2.LJII, c1378500lrp2.LJIIIIZZ);
        } else {
            c1378500lrp = null;
        }
        cutSameRootScene.f13819t = c1378500lrp;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C693630R2o it = (C693630R2o) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EditFilterScene) aLambdaS966S0100000_29.l0).f13828m = (FilterBean) it.peekContent();
        ((EditFilterScene) aLambdaS966S0100000_29.l0).LLJJJ().LIZIZ((FilterBean) it.peekContent(), IFilterListViewSelectionViewModel.FilterSelectReason.SELECT_FILTER_AND_UPDATE_UI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        PagerAdapter adapter;
        MyStickerRecyclerViewContainer myStickerRecyclerViewContainerLJJ;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ViewPager viewPager = ((EditStickerPanelScene) aLambdaS966S0100000_29.l0).getViewPager();
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C1378980lsb) && (myStickerRecyclerViewContainerLJJ = ((C1378980lsb) adapter).LJJ()) != null) {
            myStickerRecyclerViewContainerLJJ.a.LJIJJLI(new C1379460ltN(myStickerRecyclerViewContainerLJJ), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        EditStickerPanelScene editStickerPanelScene = (EditStickerPanelScene) aLambdaS966S0100000_29.l0;
        EditStickerPanelMobHelperKt.LIZIZ(editStickerPanelScene.LLJLLIL(), editStickerPanelScene.V, editStickerPanelScene.W);
        ((InterfaceC1372970liu) editStickerPanelScene.f13866Y.getValue()).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (!zBooleanValue && !C19315810an.LIZIZ(((MateSingleUserCardView) aLambdaS966S0100000_29.l0).getUser())) {
            ((MateSingleUserCardView) aLambdaS966S0100000_29.l0).getUser();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        EditEffectVideoModel editEffectVideoModel;
        LiveData liveData;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C2182511ANa c2182511ANa = (C2182511ANa) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((StreamEditScene) aLambdaS966S0100000_29.l0).v = c2182511ANa;
        if (c2182511ANa != null && (editEffectVideoModel = c2182511ANa.LJJJJLI) != null && (liveData = (LiveData) editEffectVideoModel.e.getValue()) != null) {
            liveData.observe(selectSubscribe, new C1381250lwG(new ALambdaS913S0100000_29((StreamEditScene) aLambdaS966S0100000_29.l0, 1175)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C01QL c01ql = (C01QL) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (c01ql == null) {
            return Unit.INSTANCE;
        }
        StreamEditScene streamEditScene = (StreamEditScene) aLambdaS966S0100000_29.l0;
        streamEditScene.getClass();
        new C1381250lwG(new ALambdaS913S0100000_29(streamEditScene, 1176));
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        DuxRadio duxRadio = ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).l;
        if (duxRadio == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showInProfileCheckbox");
            duxRadio = null;
        }
        duxRadio.setChecked(zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        int i;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediBooleanEvent it = (JediBooleanEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarLayout");
            view = null;
        }
        if (it.peekContent().booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediUnitEvent it = (JediUnitEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        C1384900m29 c1384900m29 = (C1384900m29) ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).o.getValue();
        ConstraintLayout constraintLayout = c1384900m29.d;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = c1384900m29.c;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        View view = ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarLayout");
            view = null;
        }
        view.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (!zBooleanValue && ((RecommendUserLargeCardView) aLambdaS966S0100000_29.l0).getMUser() != null) {
            Function1<? super Boolean, Unit> function1 = ((RecommendUserLargeCardView) aLambdaS966S0100000_29.l0).D;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            Function0<Unit> function0 = ((RecommendUserLargeCardView) aLambdaS966S0100000_29.l0).F;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        if (((StoryEditBottomBarScene) aLambdaS966S0100000_29.l0).LLLIIIIL()) {
            ((StoryEditBottomBarScene) aLambdaS966S0100000_29.l0).LLJJIJIL(zBooleanValue);
        } else {
            ((StoryEditBottomBarScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        C1378250lrQ c1378250lrQ = ((PlayerTextEditController) aLambdaS966S0100000_29.l0).LJIILJJIL;
        c1378250lrQ.getClass();
        PlayerTextEditExtraView playerTextEditExtraView = null;
        if (iIntValue > 0) {
            c1378250lrQ.LIZJ = true;
            c1378250lrQ.LIZLLL = iIntValue;
            PlayerTextEditExtraView playerTextEditExtraView2 = c1378250lrQ.LIZ;
            if (playerTextEditExtraView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
            } else {
                playerTextEditExtraView = playerTextEditExtraView2;
            }
            C915603bD.LIZIZ(playerTextEditExtraView.getEditTextLayout(), iIntValue, true);
            C1378270lrS c1378270lrS = c1378250lrQ.LJFF;
            if (c1378270lrS != null) {
                c1378270lrS.LJII(true);
            }
        } else if (c1378250lrQ.LIZJ && iIntValue == 0) {
            PlayerTextEditExtraView playerTextEditExtraView3 = c1378250lrQ.LIZ;
            if (playerTextEditExtraView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
            } else {
                playerTextEditExtraView = playerTextEditExtraView3;
            }
            C915603bD.LIZIZ(playerTextEditExtraView.getEditTextLayout(), c1378250lrQ.LIZLLL, false);
            c1378250lrQ.LIZJ = false;
            c1378250lrQ.LIZLLL = 0;
            C1378270lrS c1378270lrS2 = c1378250lrQ.LJFF;
            if (c1378270lrS2 != null) {
                c1378270lrS2.LJII(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String name = (String) obj;
        C1396120mKF c1396120mKF = (C1396120mKF) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        ((BaseBrushUIComponent) aLambdaS966S0100000_29.l0).setState(new ALambdaS80S1000000_29(name, 0));
        if (c1396120mKF != null) {
            ((BaseBrushUIComponent) aLambdaS966S0100000_29.l0).setState(new ALambdaS913S0100000_29(c1396120mKF, 86));
            InterfaceC1396280mKV interfaceC1396280mKVZ0 = ((BaseBrushUIComponent) aLambdaS966S0100000_29.l0).z0();
            if (interfaceC1396280mKVZ0 != null) {
                interfaceC1396280mKVZ0.LJIILIIL(c1396120mKF.LIZ, c1396120mKF.LIZIZ);
            }
            int iI0 = ((BaseBrushUIComponent) aLambdaS966S0100000_29.l0).I0(((BaseBrushUIComponent) aLambdaS966S0100000_29.l0).getSceneStatesContainer().getState().LJFF, name);
            InterfaceC1396280mKV interfaceC1396280mKVZ02 = ((BaseBrushUIComponent) aLambdaS966S0100000_29.l0).z0();
            if (interfaceC1396280mKVZ02 != null) {
                interfaceC1396280mKVZ02.LIZ(iI0);
            }
            InterfaceC1396280mKV interfaceC1396280mKVZ03 = ((BaseBrushUIComponent) aLambdaS966S0100000_29.l0).z0();
            if (interfaceC1396280mKVZ03 != null) {
                interfaceC1396280mKVZ03.LJIIL(name);
            }
            BrushMobHelpKt.LJIILIIL(name, ((BaseBrushUIComponent) aLambdaS966S0100000_29.l0).A0(), Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        final C2182241ALz c2182241ALz = (C2182241ALz) aLambdaS966S0100000_29.l0;
        FrameLayout frameLayout = c2182241ALz.f4566m;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
            frameLayout = null;
        }
        frameLayout.setVisibility(0);
        final float fDip2Px = UIUtils.dip2Px(c2182241ALz.getActivity(), 16.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0lJR
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                FrameLayout frameLayout2 = null;
                if (zBooleanValue) {
                    FrameLayout frameLayout3 = c2182241ALz.f4566m;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
                        frameLayout3 = null;
                    }
                    frameLayout3.setAlpha(fFloatValue);
                    FrameLayout frameLayout4 = c2182241ALz.f4566m;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
                    } else {
                        frameLayout2 = frameLayout4;
                    }
                    frameLayout2.setTranslationY(fDip2Px * (1.0f - fFloatValue));
                    return;
                }
                FrameLayout frameLayout5 = c2182241ALz.f4566m;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
                    frameLayout5 = null;
                }
                frameLayout5.setAlpha(1.0f - fFloatValue);
                FrameLayout frameLayout6 = c2182241ALz.f4566m;
                if (frameLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
                } else {
                    frameLayout2 = frameLayout6;
                }
                frameLayout2.setTranslationY(fDip2Px * fFloatValue);
            }
        });
        if (!zBooleanValue) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lJS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    FrameLayout frameLayout2 = c2182241ALz.f4566m;
                    FrameLayout frameLayout3 = null;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
                        frameLayout2 = null;
                    }
                    frameLayout2.setVisibility(8);
                    FrameLayout frameLayout4 = c2182241ALz.f4566m;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
                    } else {
                        frameLayout3 = frameLayout4;
                    }
                    frameLayout3.setTranslationY(0.0f);
                }
            });
        }
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        final EditorItem editor = (EditorItem) obj;
        final C1383010lz6 errorData = (C1383010lz6) obj2;
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        final EditorContentCorrectionManager editorContentCorrectionManager = (EditorContentCorrectionManager) aLambdaS966S0100000_29.l0;
        InterfaceC1386040m3z interfaceC1386040m3z = editorContentCorrectionManager.h;
        if (interfaceC1386040m3z != null && interfaceC1386040m3z.isShowing()) {
            editorContentCorrectionManager.LIZ();
        }
        TextView textView = editorContentCorrectionManager.e;
        if (textView != null) {
            textView.setText(errorData.LIZIZ);
        }
        TextView textView2 = editorContentCorrectionManager.e;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS29S0300000_29(editorContentCorrectionManager, editor, errorData, 6));
        }
        View view = editorContentCorrectionManager.f;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS29S0300000_29(editorContentCorrectionManager, editor, errorData, 7));
        }
        TimonTransmit.android_view_View_post(editor.b.LIZ, new Runnable() { // from class: X.0lz5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextPaint paint;
                Rect rect;
                int i;
                int width = editor.b.LIZ.getWidth();
                int height = editor.b.LIZ.getHeight();
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(editor.b.LIZ, iArr);
                int iLJ = 0;
                int i2 = iArr[0];
                int screenWidth = ScreenUtils.getScreenWidth(editorContentCorrectionManager.a);
                InterfaceC1386040m3z interfaceC1386040m3z2 = editorContentCorrectionManager.h;
                if (interfaceC1386040m3z2 != null) {
                    iLJ = interfaceC1386040m3z2.LJ();
                }
                EditText textView3 = editor.b.LIZ;
                C1383010lz6 c1383010lz6 = errorData;
                int i3 = c1383010lz6.LIZJ;
                int i4 = c1383010lz6.LIZLLL;
                Intrinsics.checkNotNullParameter(textView3, "textView");
                Layout layout = textView3.getLayout();
                if (layout == null) {
                    rect = new Rect();
                } else {
                    CharSequence text = textView3.getText();
                    if (text != null && (paint = textView3.getPaint()) != null) {
                        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView3);
                        Pair pairLIZ = C0FQ3.LIZ(layout, text, paint, i3);
                        if (pairLIZ != null) {
                            int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
                            Rect rect2 = (Rect) pairLIZ.getSecond();
                            Integer numValueOf = null;
                            for (int i5 = i3 + 1; i5 < i4 && layout.getLineForOffset(i5) == iIntValue; i5++) {
                                numValueOf = Integer.valueOf(i5);
                            }
                            if (numValueOf == null) {
                                rect = new Rect(rect2.left, rect2.top - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, rect2.right, rect2.bottom - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                            } else {
                                Pair pairLIZ2 = C0FQ3.LIZ(layout, text, paint, numValueOf.intValue());
                                if (pairLIZ2 != null) {
                                    Rect rect3 = (Rect) pairLIZ2.getSecond();
                                    rect = new Rect(Math.min(rect2.left, rect3.left), Math.min(rect2.top, rect3.top) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, Math.max(rect2.right, rect3.right), Math.max(rect2.bottom, rect3.bottom) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (rect.bottom > 0 && rect.top < height) {
                    float f = width / 2.0f;
                    int iWidth = (int) ((rect.left + (rect.width() / 2.0f)) - f);
                    if (iWidth >= 0 ? iWidth > (i = (int) ((f - (iLJ / 2.0f)) + (screenWidth - (i2 + width)))) : iWidth < (i = (int) (((iLJ / 2.0f) - f) - i2))) {
                        iWidth = i;
                    }
                    int iLIZ = rect.top + C427150GiE.LIZ(4.0d);
                    View view2 = editorContentCorrectionManager.g;
                    if (view2 != null) {
                        view2.setTranslationX(((rect.left + (rect.width() / 2.0f)) - f) - iWidth);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z3 = editorContentCorrectionManager.h;
                    if (interfaceC1386040m3z3 != null) {
                        interfaceC1386040m3z3.LJII(editor.b.LIZ, 48, true, 0.0f, iWidth, iLIZ);
                    }
                }
            }
        });
        ContentCorrectionMobUtils contentCorrectionMobUtils = editorContentCorrectionManager.c;
        String str = editorContentCorrectionManager.b;
        contentCorrectionMobUtils.getClass();
        ContentCorrectionMobUtils.LIZ(str, "show", errorData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) it.getFirst()).booleanValue()) {
            if (((com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene) aLambdaS966S0100000_29.l0).f) {
                ImagePipelineFactory.getInstance().getImagePipeline().clearMemoryCaches();
                ((com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene) aLambdaS966S0100000_29.l0).f = false;
            }
            ((com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene) aLambdaS966S0100000_29.l0).LLJJIJIL().show();
        } else {
            ((com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene) aLambdaS966S0100000_29.l0).LLJJIJIL().hide();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        Effect effect = (Effect) it.getFirst();
        AVServiceImpl.LIZ().setLastStickerId(effect.getEffectId(), effect.getResourceId(), 33);
        ((com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene) aLambdaS966S0100000_29.l0).LLJJIJIL().hide();
        InterfaceC1370190leQ interfaceC1370190leQ = ((com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelScene) aLambdaS966S0100000_29.l0).k;
        if (interfaceC1370190leQ != null) {
            interfaceC1370190leQ.LLILL(effect, (String) it.getSecond());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        Layer outLayer = (Layer) obj;
        String input = (String) obj2;
        Intrinsics.checkNotNullParameter(outLayer, "outLayer");
        Intrinsics.checkNotNullParameter(input, "input");
        Scene parentScene = ((TemplateTextLayerEditScene) aLambdaS966S0100000_29.l0).getParentScene();
        if (parentScene instanceof AbstractC2274651Dts) {
            ((AbstractC2274651Dts) parentScene).hide((TemplateTextLayerEditScene) aLambdaS966S0100000_29.l0);
        }
        TemplateTextLayerEditScene templateTextLayerEditScene = (TemplateTextLayerEditScene) aLambdaS966S0100000_29.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[enterEditPanel] onResult: id:");
        sb.append(outLayer.LIZJ());
        sb.append(" input: ");
        sb.append(input);
        StringBuilderCache.release(sb);
        templateTextLayerEditScene.getClass();
        C1G59.LJFF(C1370670lfC.LIZIZ, "TemplateTextLayerEditScene");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        ComposerBeauty beautyBean = (ComposerBeauty) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        Function2<? super ComposerBeauty, ? super Integer, Unit> function2 = ((C1369810ldo) aLambdaS966S0100000_29.l0).e;
        if (function2 != null) {
            function2.invoke(beautyBean, Integer.valueOf(iIntValue));
        }
        C1369810ldo c1369810ldo = (C1369810ldo) aLambdaS966S0100000_29.l0;
        if (!c1369810ldo.h) {
            Function3<? super String, ? super Boolean, ? super String, Unit> function3 = c1369810ldo.f;
            if (function3 != null) {
                function3.invoke(beautyBean.getCategoryId(), Boolean.TRUE, "auto");
            }
            ((C1369810ldo) aLambdaS966S0100000_29.l0).LLLLLIL(true);
        }
        ((C1369810ldo) aLambdaS966S0100000_29.l0).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        ComposerBeauty beautyBean = (ComposerBeauty) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        ((ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0).a.LJJIIZI(beautyBean);
        InterfaceC1393520mG3 beautyOnInteractListener = ((ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0).getBeautyOnInteractListener();
        if (beautyOnInteractListener != null) {
            beautyOnInteractListener.LJIILIIL(beautyBean);
        }
        ComposerBeautyViewImpl.LIZJ((ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0, beautyBean, true, true, 24);
        ((ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0).getSource().LJJIJIL(beautyBean);
        ((ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0).setBeautyShowDot(beautyBean);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DraftTransDoingScene draftTransDoingScene = (DraftTransDoingScene) aLambdaS966S0100000_29.l0;
        draftTransDoingScene.x = true;
        ((ArrayList) draftTransDoingScene.g).clear();
        draftTransDoingScene.LLJJJIL();
        DraftTransManager.LIZ().LJIIIIZZ(((ArrayList) draftTransDoingScene.g).size(), draftTransDoingScene.LLJJIJIIJIL().il1(), "click_retry", draftTransDoingScene.LLJJIJIIJIL().c);
        C1382520lyJ c1382520lyJ = draftTransDoingScene.h;
        if (c1382520lyJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1382520lyJ = null;
        }
        c1382520lyJ.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) throws Resources.NotFoundException {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        C1382410ly8 it = (C1382410ly8) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        ((DraftTransMainScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().g = true;
        ((DraftTransMainScene) aLambdaS966S0100000_29.l0).LLJJIJIIJIL().f = true;
        DraftTransMainScene draftTransMainScene = (DraftTransMainScene) aLambdaS966S0100000_29.l0;
        if (draftTransMainScene.isShowing((Scene) draftTransMainScene.e.getValue())) {
            DraftTransMainScene draftTransMainScene2 = (DraftTransMainScene) aLambdaS966S0100000_29.l0;
            draftTransMainScene2.remove((Scene) draftTransMainScene2.e.getValue(), R.animator.__res_0x7f020000);
        }
        DraftTransMainScene draftTransMainScene3 = (DraftTransMainScene) aLambdaS966S0100000_29.l0;
        draftTransMainScene3.add(R.id.iye, (Scene) draftTransMainScene3.f.getValue(), "DraftTransContentScene", R.animator.__res_0x7f020002);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        FilterBean filterBean = (FilterBean) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        FilterView filterView = ((RecordFilterPanelScene) aLambdaS966S0100000_29.l0).g;
        FilterView filterView2 = null;
        if (filterView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterView");
            filterView = null;
        }
        FilterBean selected = filterView.LJJIIJZLJL().getSelected();
        C1368260lbJ c1368260lbJ = DataFunctionsKt.LIZ;
        if (filterBean != null ? selected == null || filterBean.getId() != selected.getId() : selected != null) {
            FilterView filterView3 = ((RecordFilterPanelScene) aLambdaS966S0100000_29.l0).g;
            if (filterView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterView");
            } else {
                filterView2 = filterView3;
            }
            filterView2.LIZIZ(filterBean, IFilterListViewSelectionViewModel.FilterSelectReason.SELECT_FILTER_AND_UPDATE_UI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        CornerState corner = (CornerState) obj2;
        Intrinsics.checkNotNullParameter(corner, "corner");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (OpenNewBrush.LIZ()) {
                ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(292));
            } else {
                ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(293));
            }
            ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(new ALambdaS913S0100000_29(corner, 770));
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(294));
            ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(new ALambdaS913S0100000_29(corner, 771));
        } else {
            ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(new ALambdaS913S0100000_29(corner, 772));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Path) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1375960lnj) obj2, "<unused var>");
        if (((EditEraseComponent) aLambdaS966S0100000_29.l0).getState().LIZ == 1) {
            ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(303));
            ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(304));
            EraseMobUtils.LJII(((EditEraseComponent) aLambdaS966S0100000_29.l0).getCreationData(), ((EditEraseComponent) aLambdaS966S0100000_29.l0).o);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        C1375960lnj selectRegion = (C1375960lnj) obj2;
        Intrinsics.checkNotNullParameter((Path) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(selectRegion, "selectRegion");
        ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(305));
        ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(306));
        ((EditEraseComponent) aLambdaS966S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(307));
        EditEraseComponent editEraseComponent = (EditEraseComponent) aLambdaS966S0100000_29.l0;
        C1375920lnf c1375920lnf = editEraseComponent.n;
        if (c1375920lnf != null) {
            editEraseComponent.F0(c1375920lnf, new ALambdaS303S0300000_29(editEraseComponent, c1375920lnf, selectRegion, 26));
        }
        EraseMobUtils.LJIIIZ(((EditEraseComponent) aLambdaS966S0100000_29.l0).getCreationData(), ((EditEraseComponent) aLambdaS966S0100000_29.l0).o);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        if (zBooleanValue) {
            EditFilterScene editFilterScene = (EditFilterScene) aLambdaS966S0100000_29.l0;
            editFilterScene.LLJJJ().LIZLLL(null);
            editFilterScene.LLJJIJIIJIL().oq(null, true);
            editFilterScene.LLJJJIL(true);
            editFilterScene.LLJJIJIL().pK0();
            if (editFilterScene.n) {
                C1476405jT.LIZ.LIZ();
            }
        } else {
            ((EditFilterScene) aLambdaS966S0100000_29.l0).hidePanel();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Triple it = (Triple) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        Effect effect = (Effect) it.getFirst();
        IFoundationAVService iFoundationAVServiceLIZ = AVServiceImpl.LIZ();
        if (iFoundationAVServiceLIZ != null) {
            iFoundationAVServiceLIZ.setLastStickerId(effect.getEffectId(), effect.getResourceId(), 33);
        }
        if (!C739500Ssr.LJIILJJIL(effect) && !C739500Ssr.LJ(effect)) {
            ((InterfaceC1372970liu) ((EditStickerPanelScene) aLambdaS966S0100000_29.l0).f13866Y.getValue()).hide();
        }
        InterfaceC1375510ln0 interfaceC1375510ln0 = ((EditStickerPanelScene) aLambdaS966S0100000_29.l0).f;
        if (interfaceC1375510ln0 != null) {
            interfaceC1375510ln0.b2(effect, (String) it.getSecond(), (StickerMobParams) it.getThird());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) throws Resources.NotFoundException {
        int i;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        int dimensionPixelSize = ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070578);
        View view = ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showInProfileLayout");
            view = null;
        }
        if (zBooleanValue) {
            dimensionPixelSize += ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070579);
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).LLJJL().e.setValue(Integer.valueOf(dimensionPixelSize));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String aid;
        int awemeType;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        NotSeeHimPresenter notSeeHimPresenter = NotSeeHimPresenter.LIZ;
        C1365660lX7 c1365660lX7 = (C1365660lX7) aLambdaS966S0100000_29.l0;
        notSeeHimPresenter.getClass();
        C1402430mUQ c1402430mUQ = c1365660lX7.LIZIZ;
        if (c1402430mUQ == null || (aweme3 = c1402430mUQ.LIZ) == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        FragmentActivity fragmentActivity = c1365660lX7.LIZJ;
        Set<String> set = NotSeeHimPresenter.LIZIZ;
        if (!set.contains(aid)) {
            set.add(aid);
            Observable.just(c1402430mUQ).map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(c1402430mUQ, 128), 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS57S1300000_29(aid, c1365660lX7, c1402430mUQ, fragmentActivity, 0), 35), new AConsumerS116S0100000_29((Function1) new ALambdaS154S1100000_29(aid, fragmentActivity, 3), 35));
            String str = c1365660lX7.LJ;
            String str2 = c1365660lX7.LJFF;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "close_friends_moment_feed_page");
            if (c1402430mUQ != null && (aweme2 = c1402430mUQ.LIZ) != null) {
                awemeType = aweme2.getAwemeType();
            } else {
                awemeType = 122;
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
            if (c1402430mUQ != null) {
                aweme = c1402430mUQ.LIZ;
            } else {
                aweme = null;
            }
            eventMapBuilderNewBuilder.appendParam("moment_privacy_status", C1402410mUO.LIZJ(aweme));
            eventMapBuilderNewBuilder.appendParam("previous_page", str2);
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mute", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendNotSeeHimMob", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String command = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(command, "command");
        ((F2fGroupCreateFragment) aLambdaS966S0100000_29.l0).getClass();
        TrackerAttributionWrapper.LIZLLL("group_f2f_command_code_input_complete", "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "logF2fCommandCodeInputComplete", "()V", "0");
        ((F2fGroupCreateFragment) aLambdaS966S0100000_29.l0).vV().setInputCommandNo(iIntValue + 1);
        F2fGroupCreateFragment f2fGroupCreateFragment = (F2fGroupCreateFragment) aLambdaS966S0100000_29.l0;
        Disposable disposable = f2fGroupCreateFragment.g;
        if (disposable != null) {
            disposable.dispose();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Disposable disposableSubscribe = f2fGroupCreateFragment.uV().Yk1().flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS154S1100000_29(f2fGroupCreateFragment, command, 6), 15)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS23S1100100_29(f2fGroupCreateFragment, jCurrentTimeMillis, command, 0), 77), new AConsumerS116S0100000_29((Function1) new ALambdaS55S0100100_29(f2fGroupCreateFragment, jCurrentTimeMillis, 4), 77), new Action() { // from class: X.0lRB
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
        f2fGroupCreateFragment.g = disposableSubscribe;
        f2fGroupCreateFragment.f.add(disposableSubscribe);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        LaunchConfig playerConfig;
        Mob mob;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().addMemoryTypes(CollectionsKt__CollectionsJVMKt.listOf(MemoryType.LOCAL));
            List<Aweme> list = MemoriesDataCenter.LIZ;
            if (MemoriesDataCenter.LIZLLL(((MemoriesListScene) aLambdaS966S0100000_29.l0).B).isEmpty()) {
                InterfaceC1387110m5i interfaceC1387110m5iLLJJL = ((MemoriesListScene) aLambdaS966S0100000_29.l0).LLJJL();
                final MemoriesListScene memoriesListScene = (MemoriesListScene) aLambdaS966S0100000_29.l0;
                interfaceC1387110m5iLLJJL.Jj1(new InterfaceC1386830m5G() { // from class: X.0m5g
                    @Override // X.InterfaceC1386830m5G
                    public final void onEmpty() {
                        CreativeStyleToastFactory.LIZJ(memoriesListScene.getActivity(), memoriesListScene.getActivity().getString(R.string.__res_0x7f1157a9));
                    }

                    @Override // X.InterfaceC1386830m5G
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MemoriesListScene fetch local memory error: ");
                        sb.append(e.getMessage());
                        C1387700m6f.LJ(StringBuilderCache.release(sb));
                    }
                });
            } else {
                InterfaceC1387110m5i interfaceC1387110m5iLLJJL2 = ((MemoriesListScene) aLambdaS966S0100000_29.l0).LLJJL();
                final MemoriesListScene memoriesListScene2 = (MemoriesListScene) aLambdaS966S0100000_29.l0;
                interfaceC1387110m5iLLJJL2.Pe1(new InterfaceC1386830m5G() { // from class: X.0m5h
                    @Override // X.InterfaceC1386830m5G
                    public final void onEmpty() {
                        CreativeStyleToastFactory.LIZJ(memoriesListScene2.getActivity(), memoriesListScene2.getActivity().getString(R.string.__res_0x7f1157a9));
                    }

                    @Override // X.InterfaceC1386830m5G
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MemoriesListScene fetch local memory error: ");
                        sb.append(e.getMessage());
                        C1387700m6f.LJ(StringBuilderCache.release(sb));
                    }
                });
            }
        }
        if (zBooleanValue2) {
            LaunchConfig playerConfig2 = ((MemoriesListScene) aLambdaS966S0100000_29.l0).LLJZIJLIL().getPlayerConfig();
            LaunchConfig playerConfig3 = ((MemoriesListScene) aLambdaS966S0100000_29.l0).LLJZIJLIL().getPlayerConfig();
            if ((playerConfig3 == null || (mob = playerConfig3.getMob()) == null || mob.getMobTitle() == null) && (playerConfig = ((MemoriesListScene) aLambdaS966S0100000_29.l0).LLJZIJLIL().getPlayerConfig()) != null) {
                playerConfig.getScene();
            }
            MemoriesPlayerMob.LJI(zBooleanValue, "inside_flashback", playerConfig2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        EditPageBeautyInfo editPageBeautyInfo;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        if (zBooleanValue) {
            final EditBeautyScene editBeautyScene = (EditBeautyScene) aLambdaS966S0100000_29.l0;
            C1393310mFi c1393310mFi = editBeautyScene.LLJJIJIIJIL().b;
            EditPageBeautyInfo editPageBeautyInfo2 = c1393310mFi.LIZLLL;
            if (editPageBeautyInfo2 != null) {
                c1393310mFi.LIZJ = editPageBeautyInfo2;
            }
            EditPageBeautyInfo editPageBeautyInfo3 = c1393310mFi.LIZJ;
            if (editPageBeautyInfo3 == null || (editPageBeautyInfo = editPageBeautyInfo3.deepCopy()) == null) {
                editPageBeautyInfo = new EditPageBeautyInfo();
            }
            c1393310mFi.LIZLLL = editPageBeautyInfo;
            C1393660mGH c1393660mGH = editBeautyScene.l;
            if (c1393660mGH != null) {
                c1393660mGH.LIZ();
            }
            InternalBeautyPanel internalBeautyPanel = editBeautyScene.e;
            if (internalBeautyPanel == null) {
                InterfaceC1393240mFb source = editBeautyScene.a;
                Function1<C1393100mFN, Unit> configBuilder = editBeautyScene.b;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
                C1393080mFL c1393080mFL = null;
                C1393340mFl c1393340mFl = new C1393340mFl(source, null, configBuilder);
                Activity activityRequireActivity = editBeautyScene.requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                ViewGroup viewGroup = (ViewGroup) editBeautyScene.i.getValue();
                Intrinsics.checkNotNullExpressionValue(viewGroup, "<get-beautyPanelRoot>(...)");
                InterfaceC1393770mGS interfaceC1393770mGS = new InterfaceC1393770mGS() { // from class: X.0mFk
                    @Override // X.InterfaceC1393770mGS
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void onDismiss() {
                        EditBeautyScene editBeautyScene2 = editBeautyScene;
                        editBeautyScene2.g = false;
                        C0GX3 c0gx3 = editBeautyScene2.f;
                        if (c0gx3 != null) {
                            c0gx3.LJJIJIIJIL(editBeautyScene2.f13812m);
                        }
                        editBeautyScene.LLJJIJIL().ib0(C719470S3y.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"), editBeautyScene.LLJJJIL(), editBeautyScene.LLJJJ(), editBeautyScene.LLJJL(), 0));
                        View view = editBeautyScene.h;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        ((View) editBeautyScene.i.getValue()).setClickable(false);
                        ImageView imageView = editBeautyScene.o;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        FrameLayout frameLayout = editBeautyScene.n;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(8);
                        }
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void onShow() {
                        EditBeautyScene editBeautyScene2 = editBeautyScene;
                        C0GX3 c0gx3 = editBeautyScene2.f;
                        if (c0gx3 != null) {
                            c0gx3.LJJLIL(editBeautyScene2.f13812m);
                        }
                        EditBeautyScene editBeautyScene3 = editBeautyScene;
                        editBeautyScene3.g = true;
                        editBeautyScene3.LLJJIJIL().ib0(C719470S3y.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"), editBeautyScene.LLJJJIL(), editBeautyScene.LLJJJ(), editBeautyScene.LLJJL(), 0, 0, false, false, 960));
                        VEVideoEditor vEVideoEditorSA = editBeautyScene.LLJJIJIL().sA();
                        if (vEVideoEditorSA != null) {
                            vEVideoEditorSA.LJJ().LJIIL(true);
                        }
                        View view = editBeautyScene.h;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        ((View) editBeautyScene.i.getValue()).setClickable(true);
                        EditBeautyScene editBeautyScene4 = editBeautyScene;
                        editBeautyScene4.p = false;
                        FrameLayout frameLayout = editBeautyScene4.n;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(0);
                        }
                        ImageView imageView = editBeautyScene.o;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void LJFF(List paths) {
                        Intrinsics.checkNotNullParameter(paths, "paths");
                        editBeautyScene.LLJJIJIIJIL().Yk1(paths);
                        EditBeautyScene editBeautyScene2 = editBeautyScene;
                        if (!editBeautyScene2.p) {
                            editBeautyScene2.LLIL();
                        }
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void LJ(List oldPaths, List newPaths) {
                        C0S1H c0s1h;
                        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
                        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
                        EditBeautyViewModel editBeautyViewModelLLJJIJIIJIL = editBeautyScene.LLJJIJIIJIL();
                        editBeautyViewModelLLJJIJIIJIL.getClass();
                        C713400Rrr c713400Rrr = editBeautyViewModelLLJJIJIIJIL.a;
                        c713400Rrr.getClass();
                        if (c713400Rrr.LIZIZ && (c0s1h = c713400Rrr.LIZ) != null) {
                            C715310Ruw.LIZLLL("BtyCompMgr#replaceNodes", c0s1h, new ALambdaS240S0300000_17(oldPaths, (List<BeautyComposerInfo>) newPaths, (List<BeautyComposerInfo>) c713400Rrr, (C713400Rrr) 202));
                        }
                        EditBeautyScene editBeautyScene2 = editBeautyScene;
                        if (!editBeautyScene2.p) {
                            editBeautyScene2.LLIL();
                        }
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final int[] checkComposerNodeExclusion(String nodePath, String nodeKey) {
                        int[] iArrCheckComposerNodeExclusion;
                        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
                        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
                        EditBeautyViewModel editBeautyViewModelLLJJIJIIJIL = editBeautyScene.LLJJIJIIJIL();
                        editBeautyViewModelLLJJIJIIJIL.getClass();
                        C713400Rrr c713400Rrr = editBeautyViewModelLLJJIJIIJIL.a;
                        c713400Rrr.getClass();
                        if (!c713400Rrr.LIZIZ) {
                            return new int[1];
                        }
                        C0S1H c0s1h = c713400Rrr.LIZ;
                        if (c0s1h != null && (iArrCheckComposerNodeExclusion = c0s1h.checkComposerNodeExclusion(nodePath, nodeKey)) != null) {
                            return iArrCheckComposerNodeExclusion;
                        }
                        return new int[1];
                    }

                    @Override // X.InterfaceC1393770mGS
                    public final void updateComposerNode(String path, String nodeTag, float f) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
                        editBeautyScene.LLJJIJIIJIL().Zk1(path, nodeTag, f);
                        EditBeautyScene editBeautyScene2 = editBeautyScene;
                        if (!editBeautyScene2.p) {
                            editBeautyScene2.LLIL();
                        }
                    }
                };
                BeautyContext beautyContext = BeautyContext.INSTANCE;
                editBeautyScene.e = (InternalBeautyPanel) c1393340mFl.LIZ(activityRequireActivity, viewGroup, interfaceC1393770mGS, beautyContext.enableQuickShootExperiment());
                beautyContext.setSupportSeekClear(true);
                beautyContext.setToastImpl(new InterfaceC1366660lYj() { // from class: X.0mF4
                    @Override // X.InterfaceC1366660lYj
                    public final void LIZ(Context context, String msg) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C1773190w8Q.LIZJ(CukaieToast.LJ, context, msg).LIZ();
                    }
                });
                InternalBeautyPanel internalBeautyPanel2 = editBeautyScene.e;
                if (internalBeautyPanel2 != null) {
                    internalBeautyPanel2.p = editBeautyScene.l;
                    C1393120mFP c1393120mFP = internalBeautyPanel2.e;
                    if (c1393120mFP == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listBusiness");
                        c1393120mFP = null;
                    }
                    c1393120mFP.LIZIZ = internalBeautyPanel2.p;
                    C1393230mFa c1393230mFa = internalBeautyPanel2.i;
                    if (c1393230mFa == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBarBusiness");
                        c1393230mFa = null;
                    }
                    c1393230mFa.LIZJ = internalBeautyPanel2.p;
                    internalBeautyPanel2.LIZIZ().LIZJ = internalBeautyPanel2.p;
                    C1393080mFL c1393080mFL2 = internalBeautyPanel2.g;
                    if (c1393080mFL2 != null) {
                        c1393080mFL = c1393080mFL2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("tabViewBusiness");
                    }
                    c1393080mFL.LIZJ = internalBeautyPanel2.p;
                }
            } else {
                ViewGroup viewGroup2 = (ViewGroup) editBeautyScene.i.getValue();
                Intrinsics.checkNotNullExpressionValue(viewGroup2, "<get-beautyPanelRoot>(...)");
                internalBeautyPanel.setContainer(viewGroup2);
            }
            InternalBeautyPanel internalBeautyPanel3 = editBeautyScene.e;
            if (internalBeautyPanel3 != null) {
                internalBeautyPanel3.show();
            }
            C1393660mGH c1393660mGH2 = editBeautyScene.l;
            if (c1393660mGH2 != null) {
                c1393660mGH2.LJII();
            }
        } else {
            InternalBeautyPanel internalBeautyPanel4 = ((EditBeautyScene) aLambdaS966S0100000_29.l0).e;
            if (internalBeautyPanel4 != null) {
                internalBeautyPanel4.hide();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        boolean z;
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediPairEvent it = (JediPairEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pairPeekContent = it.peekContent();
        String str = (String) pairPeekContent.getFirst();
        String str2 = (String) pairPeekContent.getSecond();
        try {
            if (str2.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            ViewGroup viewGroup = null;
            if (z) {
                String strLJII = BgImageHelper.LJII(str2);
                if (BgImageHelper.LIZ(strLJII)) {
                    ViewGroup viewGroup2 = ((TextContentScene) aLambdaS966S0100000_29.l0).h;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                    } else {
                        viewGroup = viewGroup2;
                    }
                    viewGroup.setBackground(new BitmapDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJII)));
                }
            } else {
                ViewGroup viewGroup3 = ((TextContentScene) aLambdaS966S0100000_29.l0).h;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                } else {
                    viewGroup = viewGroup3;
                }
                viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                ((TextContentScene) aLambdaS966S0100000_29.l0).getView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.con4.TextContentScene$initObserve$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) throws JSONException {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediTripeEvent it = (JediTripeEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        C1023170cci c1023170cciLIZ = ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).LLJJIJIL().LIZ((String) it.peekContent().getFirst(), (String) it.peekContent().getThird());
        ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).LLJLLL(Intrinsics.areEqual(c1023170cciLIZ.LIZIZ, "#000000"));
        InterfaceC720000S5z interfaceC720000S5zLLJJJ = ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).LLJJJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", "all_text_color");
        jSONObject.put("data", c1023170cciLIZ.LIZIZ);
        interfaceC720000S5zLLJJJ.z90("editor.onClickToolbar", jSONObject);
        if (C3126012z.LIZ) {
            Lazy lazy = BgImageHelper.LIZ;
            String strLJII = BgImageHelper.LJII(c1023170cciLIZ.LIZJ);
            if (strLJII != null && strLJII.length() != 0) {
                try {
                    new File(strLJII).setLastModified(System.currentTimeMillis());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.co.ctf", "trumod3ti", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediPairEvent it = (JediPairEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pairPeekContent = it.peekContent();
        final C1384900m29 c1384900m29 = (C1384900m29) ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).o.getValue();
        int iIntValue = ((Number) pairPeekContent.getFirst()).intValue();
        String str = (String) pairPeekContent.getSecond();
        View view = null;
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                c1384900m29.getClass();
            } else {
                ConstraintLayout constraintLayout = c1384900m29.d;
                if (constraintLayout != null && constraintLayout.getVisibility() == 8) {
                    ConstraintLayout constraintLayout2 = c1384900m29.d;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(0);
                    }
                    ConstraintLayout constraintLayout3 = c1384900m29.c;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setVisibility(8);
                    }
                }
                HashTagStickerListView hashTagStickerListView = c1384900m29.f;
                if (hashTagStickerListView != null) {
                    hashTagStickerListView.LIZLLL(str);
                }
                CreativeMonitorExperiment.LJII("click_tag_entrance", new ALambdaS901S0100000_17(c1384900m29, 878));
            }
        } else {
            ConstraintLayout constraintLayout4 = c1384900m29.c;
            if (constraintLayout4 != null && constraintLayout4.getVisibility() == 8) {
                ConstraintLayout constraintLayout5 = c1384900m29.c;
                if (constraintLayout5 != null) {
                    constraintLayout5.setVisibility(0);
                }
                ConstraintLayout constraintLayout6 = c1384900m29.d;
                if (constraintLayout6 != null) {
                    constraintLayout6.setVisibility(8);
                }
            }
            if (str != null && str.length() != 0) {
                AtFriendViewDelegate atFriendViewDelegate = c1384900m29.e;
                if (atFriendViewDelegate != null) {
                    atFriendViewDelegate.LIZLLL(null, str);
                }
            } else {
                AtFriendViewDelegate atFriendViewDelegate2 = c1384900m29.e;
                if (atFriendViewDelegate2 != null) {
                    atFriendViewDelegate2.LIZIZ();
                }
            }
            ConstraintLayout constraintLayout7 = c1384900m29.c;
            if (constraintLayout7 != null) {
                TimonTransmit.android_view_View_post(constraintLayout7, new Runnable() { // from class: X.0m2E
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        ConstraintLayout constraintLayout8 = c1384900m29.c;
                        if (constraintLayout8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout8, R.id.qqj)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.performAccessibilityAction(64, null);
                        }
                    }
                });
            }
            CreativeMonitorExperiment.LJII("click_at_entrance", new ALambdaS901S0100000_17(c1384900m29, 877));
        }
        View view2 = ((KeyBoardToolbarScene) aLambdaS966S0100000_29.l0).i;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarLayout");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        BaseJediView selectNonNullSubscribe = (BaseJediView) obj;
        JediPairEvent it = (JediPairEvent) obj2;
        Intrinsics.checkNotNullParameter(selectNonNullSubscribe, "$this$selectNonNullSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((EcAssetPreviewScene) aLambdaS966S0100000_29.l0).c = true;
        Pair pairPeekContent = it.peekContent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAssetPreviewScene [previewStartEvent] position: ");
        sb.append(((Number) pairPeekContent.getFirst()).intValue());
        sb.append(", state: ");
        sb.append(((Boolean) pairPeekContent.getSecond()).booleanValue());
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        EcAssetPreviewScene ecAssetPreviewScene = (EcAssetPreviewScene) aLambdaS966S0100000_29.l0;
        int iIntValue = ((Number) pairPeekContent.getFirst()).intValue();
        List<C528780Khl> arrayList = ((EcAssetPreviewScene) aLambdaS966S0100000_29.l0).LLJJIJIL().LJFF;
        ecAssetPreviewScene.getClass();
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.isEmpty()) {
            ecAssetPreviewScene.LLJJJIL().setAdapter(null);
            ((EcAssetPreviewViewModel) ecAssetPreviewScene.h.getValue()).Yk1();
        } else {
            ecAssetPreviewScene.LLJJJ().eG0(arrayList, AFLambdaS421S0000000_8.get$arr$(90));
            ((ArrayList) ecAssetPreviewScene.g).clear();
            ((ArrayList) ecAssetPreviewScene.g).addAll(arrayList);
            ecAssetPreviewScene.e = iIntValue;
            if (iIntValue >= ((ArrayList) ecAssetPreviewScene.g).size()) {
                ecAssetPreviewScene.e = ((ArrayList) ecAssetPreviewScene.g).size() - 1;
            }
            C1390050mAS c1390050mAS = (C1390050mAS) ecAssetPreviewScene.z.getValue();
            Collection arrayList2 = ecAssetPreviewScene.g;
            if (arrayList2 == null) {
                c1390050mAS.getClass();
                arrayList2 = new ArrayList();
            }
            ((ArrayList) c1390050mAS.f).clear();
            ((ArrayList) c1390050mAS.f).addAll(arrayList2);
            c1390050mAS.notifyDataSetChanged();
            ecAssetPreviewScene.LLJJJIL().setAdapter((PagerAdapter) ecAssetPreviewScene.z.getValue());
            ecAssetPreviewScene.LLJJJIL().setCurrentItem(ecAssetPreviewScene.e);
            ecAssetPreviewScene.f = (C528780Khl) ((ArrayList) ecAssetPreviewScene.g).get(ecAssetPreviewScene.e);
            ecAssetPreviewScene.LLJJL().a.setValue(ecAssetPreviewScene.f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String content;
        EffectTextManager effectTextManager;
        String content2;
        String string;
        boolean z;
        String str;
        boolean z2;
        Object objFirstOrNull;
        AbstractC1371610lgi abstractC1371610lgi;
        AbstractC1371610lgi abstractC1371610lgi2;
        String str2;
        RecCoverTitleBean recCoverTitleBean = (RecCoverTitleBean) obj;
        String str3 = "";
        if (!((Boolean) obj2).booleanValue() && (effectTextManager = ((RecTitleScene) aLambdaS966S0100000_29.l0).d) != null) {
            if (recCoverTitleBean != null) {
                content2 = recCoverTitleBean.getContent();
                string = Long.valueOf(recCoverTitleBean.getId()).toString();
            } else {
                content2 = null;
                string = null;
            }
            AbstractC1371610lgi abstractC1371610lgi3 = effectTextManager.e;
            if (abstractC1371610lgi3 != null && C1384460m1R.LIZIZ(abstractC1371610lgi3)) {
                z = true;
            } else {
                z = false;
            }
            AbstractC1371610lgi abstractC1371610lgi4 = effectTextManager.e;
            if (abstractC1371610lgi4 != null && !z) {
                if (C1384460m1R.LJ(abstractC1371610lgi4)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    AbstractC1371610lgi abstractC1371610lgi5 = effectTextManager.e;
                    Intrinsics.checkNotNull(abstractC1371610lgi5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleTextLayer");
                    C1371560lgd c1371560lgd = (C1371560lgd) abstractC1371610lgi5;
                    objFirstOrNull = c1371560lgd.LJIIL;
                    c1371560lgd.LJIIL = content2;
                    c1371560lgd.LJII = "recommend";
                    effectTextManager.LJIIIIZZ();
                } else {
                    AbstractC1371610lgi abstractC1371610lgi6 = effectTextManager.e;
                    if (abstractC1371610lgi6 != null && C1384460m1R.LJI(abstractC1371610lgi6)) {
                        AbstractC1371610lgi abstractC1371610lgi7 = effectTextManager.e;
                        Intrinsics.checkNotNull(abstractC1371610lgi7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleTextTemplateLayer");
                        C1371550lgc c1371550lgc = (C1371550lgc) abstractC1371610lgi7;
                        objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) c1371550lgc.LJIIL);
                        List<String> list = c1371550lgc.LJIIL;
                        if (content2 == null) {
                            content2 = "";
                        }
                        list.add(0, content2);
                        c1371550lgc.LJII = "recommend";
                        effectTextManager.LJIIIIZZ();
                    } else {
                        objFirstOrNull = null;
                    }
                }
                String str4 = (String) objFirstOrNull;
                if (str4 != null && (((abstractC1371610lgi = effectTextManager.e) != null && C1384460m1R.LJ(abstractC1371610lgi)) || ((abstractC1371610lgi2 = effectTextManager.e) != null && C1384460m1R.LJI(abstractC1371610lgi2)))) {
                    AbstractC1371610lgi abstractC1371610lgi8 = effectTextManager.e;
                    if (abstractC1371610lgi8 == null || (str2 = abstractC1371610lgi8.LIZ) == null) {
                        str2 = "";
                    }
                    effectTextManager.b.LJIILLIIL(new C1371480lgV(str2, new C1371500lgX(str4), null));
                }
            } else {
                if (string == null) {
                    str = "";
                } else {
                    str = string;
                }
                C1371560lgd c1371560lgdLJ = EffectTextManager.LJ(effectTextManager, content2, string, "recommend", str);
                effectTextManager.LJII(c1371560lgdLJ);
                effectTextManager.LIZJ().LJIILIIL(c1371560lgdLJ);
            }
        }
        if (((RecTitleScene) aLambdaS966S0100000_29.l0).c != null) {
            if (recCoverTitleBean != null && (content = recCoverTitleBean.getContent()) != null) {
                str3 = content;
            }
            NewCoverMob.LJIILL("recommend_text_tab", str3);
        }
        C765800TuB c765800TuB = ((RecTitleScene) aLambdaS966S0100000_29.l0).e;
        if (c765800TuB != null) {
            c765800TuB.LJIIIIZZ = 1;
            if (recCoverTitleBean != null && recCoverTitleBean.getContent() != null && (c765800TuB.LJIIJ.isEmpty() || c765800TuB.LJIIJ.size() < 3)) {
                c765800TuB.LJIIJ.add(recCoverTitleBean.getContent());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        ComposerBeauty composerBeauty;
        ComposerBeauty composerBeauty2 = (ComposerBeauty) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(composerBeauty2, "composerBeauty");
        ((ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0).a.LJJIIZI(composerBeauty2);
        InterfaceC1393520mG3 beautyOnInteractListener = ((ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0).getBeautyOnInteractListener();
        if (beautyOnInteractListener != null) {
            beautyOnInteractListener.LJIILIIL(composerBeauty2);
        }
        Object obj3 = null;
        if (composerBeauty2.isCollectionType()) {
            composerBeauty = composerBeauty2;
        } else {
            composerBeauty = null;
        }
        if (composerBeauty != null) {
            ComposerBeautyViewImpl composerBeautyViewImpl = (ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0;
            composerBeautyViewImpl.C = composerBeauty;
            InterfaceC1393130mFQ beautyBuried = composerBeautyViewImpl.getBeautyBuried();
            if (beautyBuried != null) {
                beautyBuried.LJIIL(composerBeauty, composerBeautyViewImpl.getSource().LJJIJL());
            }
            composerBeautyViewImpl.o.setText(composerBeauty.getEffect().getName());
            composerBeautyViewImpl.f13074m.setVisibility(0);
            composerBeautyViewImpl.LIZ(false);
            composerBeautyViewImpl.E = true;
            InterfaceC1393130mFQ interfaceC1393130mFQ = composerBeautyViewImpl.d;
            if (interfaceC1393130mFQ != null) {
                interfaceC1393130mFQ.LJIIIZ(composerBeautyViewImpl.F);
            }
            composerBeautyViewImpl.F = null;
            InterfaceC1393520mG3 beautyOnInteractListener2 = composerBeautyViewImpl.getBeautyOnInteractListener();
            if (beautyOnInteractListener2 != null) {
                beautyOnInteractListener2.LJ(composerBeauty);
            }
            String strLJJJJLL = composerBeautyViewImpl.getSource().LJJJJLL(composerBeauty);
            List<ComposerBeauty> childList = composerBeauty.getChildList();
            if (childList != null) {
                C1369810ldo.LLLLJI(composerBeautyViewImpl.B, childList, false, false, false, 14);
                Map<String, Integer> value = composerBeautyViewImpl.a.LJIJI().getValue();
                if (value != null) {
                    for (Map.Entry<String, Integer> entry : value.entrySet()) {
                        Iterator<ComposerBeauty> it = composerBeautyViewImpl.B.d.iterator();
                        while (it.hasNext()) {
                            it.next().setDownloadState(entry.getValue().intValue());
                            composerBeautyViewImpl.B.notifyDataSetChanged();
                        }
                    }
                }
                Iterator<T> it2 = childList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((ComposerBeauty) next).getEffect().getResourceId(), strLJJJJLL)) {
                        obj3 = next;
                        break;
                    }
                }
                ComposerBeautyViewImpl.LIZJ(composerBeautyViewImpl, (ComposerBeauty) obj3, true, false, 28);
            }
        } else {
            ComposerBeautyViewImpl composerBeautyViewImpl2 = (ComposerBeautyViewImpl) aLambdaS966S0100000_29.l0;
            InterfaceC1393130mFQ beautyBuried2 = composerBeautyViewImpl2.getBeautyBuried();
            if (beautyBuried2 != null) {
                beautyBuried2.LJIIL(composerBeauty2, composerBeautyViewImpl2.getSource().LJJIJL());
            }
            ComposerBeautyViewImpl.LIZJ(composerBeautyViewImpl2, composerBeauty2, false, true, 26);
            composerBeautyViewImpl2.getSource().LJJIJ(composerBeauty2);
            composerBeautyViewImpl2.setBeautyShowDot(composerBeauty2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String strLIZIZ;
        Object next;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Pair it = (Pair) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DraftTransDoingScene draftTransDoingScene = (DraftTransDoingScene) aLambdaS966S0100000_29.l0;
        C1382510lyI c1382510lyI = (C1382510lyI) it.getFirst();
        DraftTransStatus draftTransStatus = (DraftTransStatus) it.getSecond();
        TextView textView = null;
        if (draftTransDoingScene.LLJJIJIIJIL().e) {
            if (c1382510lyI == null || (strLIZIZ = c1382510lyI.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            Iterator it2 = ((ArrayList) draftTransDoingScene.g).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((C1382370ly4) next).LIZ.LIZIZ(), strLIZIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1382370ly4 c1382370ly4 = (C1382370ly4) next;
            if (c1382370ly4 != null) {
                Intrinsics.checkNotNullParameter(draftTransStatus, "<set-?>");
                c1382370ly4.LIZIZ = draftTransStatus;
                int iIndexOf = ((ArrayList) draftTransDoingScene.g).indexOf(c1382370ly4);
                if (iIndexOf >= 0) {
                    C1382520lyJ c1382520lyJ = draftTransDoingScene.h;
                    if (c1382520lyJ == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        c1382520lyJ = null;
                    }
                    c1382520lyJ.notifyItemChanged(iIndexOf);
                }
            }
            if (draftTransStatus.isCompleted()) {
                TextView textView2 = draftTransDoingScene.d;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCount");
                } else {
                    textView = textView2;
                }
                String string = draftTransDoingScene.requireSceneContext().getString(R.string.__res_0x7f112052);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(draftTransDoingScene.LLJJIJIIJIL().k.get()), Integer.valueOf(draftTransDoingScene.LLJJIJIIJIL().i)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
        } else if (c1382510lyI != null) {
            if (draftTransStatus == DraftTransStatus.SUCCESS) {
                ((ArrayList) draftTransDoingScene.g).add(0, new C1382370ly4(c1382510lyI, draftTransStatus));
                C1382520lyJ c1382520lyJ2 = draftTransDoingScene.h;
                if (c1382520lyJ2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c1382520lyJ2 = null;
                }
                c1382520lyJ2.notifyItemInserted(0);
                C1382520lyJ c1382520lyJ3 = draftTransDoingScene.h;
                if (c1382520lyJ3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c1382520lyJ3 = null;
                }
                c1382520lyJ3.notifyItemRangeChanged(0, ((ArrayList) draftTransDoingScene.g).size());
                if (!draftTransDoingScene.i) {
                    RecyclerView recyclerView = draftTransDoingScene.f;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvList");
                        recyclerView = null;
                    }
                    recyclerView.scrollToPosition(0);
                }
                if (draftTransDoingScene.j) {
                    draftTransDoingScene.j = false;
                    BuildersKt__Builders_commonKt.launch$default(draftTransDoingScene.LLJJIJIIJIL().a, null, null, new DraftTransDoingScene$insertDescWrapList$1(null), 3, null);
                }
            }
            if (draftTransStatus.isCompleted()) {
                TextView textView3 = draftTransDoingScene.d;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCount");
                } else {
                    textView = textView3;
                }
                String string2 = draftTransDoingScene.requireSceneContext().getString(R.string.__res_0x7f112052);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(draftTransDoingScene.LLJJIJIIJIL().k.get()), Integer.valueOf(draftTransDoingScene.LLJJIJIIJIL().i)}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView.setText(str2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS966S0100000_29 aLambdaS966S0100000_29, Object obj, Object obj2) {
        String str;
        C1382370ly4 c1382370ly4;
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        DraftTransDoingScene draftTransDoingScene = (DraftTransDoingScene) aLambdaS966S0100000_29.l0;
        ImageView imageView = draftTransDoingScene.b;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f082757);
        ImageView imageView2 = draftTransDoingScene.c;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIconArrow");
            imageView2 = null;
        }
        imageView2.setVisibility(4);
        AnimatorSet animatorSet = draftTransDoingScene.q;
        if (animatorSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arrowAnimatorSet");
            animatorSet = null;
        }
        animatorSet.cancel();
        int i = draftTransDoingScene.LLJJIJIIJIL().l.get();
        int i2 = draftTransDoingScene.LLJJIJIIJIL().k.get();
        InterfaceC1382320lxz interfaceC1382320lxzLIZ = DraftTransManager.LIZ();
        if (!draftTransDoingScene.x) {
            str = "click_confirm_draft_transfer";
        } else {
            str = "click_retry";
        }
        interfaceC1382320lxzLIZ.LJ(new C1382380ly5(draftTransDoingScene.LLJJIJIIJIL().i, str, i2, i, draftTransDoingScene.LLJJIJIIJIL().c, draftTransDoingScene.LLJJIJIIJIL().il1()));
        if (i2 > 0) {
            draftTransDoingScene.LLJJIJIIJIL().f = false;
        }
        if (draftTransDoingScene.LLJJIJIIJIL().e) {
            if (i > 0) {
                ConstraintLayout constraintLayout = draftTransDoingScene.r;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clCompletePrompt");
                    constraintLayout = null;
                }
                constraintLayout.setVisibility(0);
                ConstraintLayout constraintLayout2 = draftTransDoingScene.f13111t;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clFailedPrompt");
                    constraintLayout2 = null;
                }
                C948403gV.LIZ(constraintLayout2);
                TextView textView2 = draftTransDoingScene.u;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvFailedCount");
                    textView2 = null;
                }
                String string = draftTransDoingScene.requireSceneContext().getString(R.string.__res_0x7f11200f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView2.setText(str2);
                ((ArrayList) draftTransDoingScene.g).clear();
                List<C1382370ly4> list = draftTransDoingScene.g;
                CopyOnWriteArrayList<C1382510lyI> copyOnWriteArrayList = draftTransDoingScene.LLJJIJIIJIL().B;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
                Iterator<C1382510lyI> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    C1382510lyI next = it2.next();
                    if (draftTransDoingScene.LLJJIJIIJIL().D.contains(next.LIZIZ())) {
                        Intrinsics.checkNotNull(next);
                        c1382370ly4 = new C1382370ly4(next, DraftTransStatus.NOT_SUPPORT);
                    } else {
                        Intrinsics.checkNotNull(next);
                        c1382370ly4 = new C1382370ly4(next, DraftTransStatus.FAILED);
                    }
                    arrayList.add(c1382370ly4);
                }
                ((ArrayList) list).addAll(arrayList);
                C1382520lyJ c1382520lyJ = draftTransDoingScene.h;
                if (c1382520lyJ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c1382520lyJ = null;
                }
                c1382520lyJ.notifyDataSetChanged();
            } else {
                ConstraintLayout constraintLayout3 = draftTransDoingScene.r;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clCompletePrompt");
                    constraintLayout3 = null;
                }
                constraintLayout3.setVisibility(8);
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(draftTransDoingScene.LLJJIJIIJIL().a, C0MDT.LIZ, null, new DraftTransDoingScene$updateCompleteUI$2(i2, draftTransDoingScene, null), 2, null);
        }
        if (i2 <= 0) {
            if (draftTransDoingScene.LLJJIJIIJIL().e) {
                TextView textView3 = draftTransDoingScene.e;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDevice");
                } else {
                    textView = textView3;
                }
                String string2 = draftTransDoingScene.requireSceneContext().getString(R.string.__res_0x7f11202e);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str3 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView.setText(str3);
            } else {
                TextView textView4 = draftTransDoingScene.e;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDevice");
                } else {
                    textView = textView4;
                }
                textView.setText(draftTransDoingScene.requireSceneContext().getString(R.string.__res_0x7f112012));
            }
        } else if (i <= 0) {
            if (draftTransDoingScene.LLJJIJIIJIL().e) {
                TextView textView5 = draftTransDoingScene.e;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDevice");
                } else {
                    textView = textView5;
                }
                textView.setText(draftTransDoingScene.requireSceneContext().getString(R.string.__res_0x7f11206b));
            } else {
                TextView textView6 = draftTransDoingScene.e;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDevice");
                } else {
                    textView = textView6;
                }
                textView.setText(draftTransDoingScene.requireSceneContext().getString(R.string.__res_0x7f11205a));
            }
        } else {
            TextView textView7 = draftTransDoingScene.e;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDevice");
            } else {
                textView = textView7;
            }
            String string3 = draftTransDoingScene.requireSceneContext().getString(R.string.__res_0x7f11202e);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str4 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textView.setText(str4);
        }
        return Unit.INSTANCE;
    }
}
