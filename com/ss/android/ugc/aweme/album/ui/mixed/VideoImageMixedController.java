package com.ss.android.ugc.aweme.album.ui.mixed;

import X.AbstractC1880370yvI;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.C04AB;
import X.C05U6;
import X.C0QMF;
import X.C0QNG;
import X.C0QO0;
import X.C0QO7;
import X.C0QOB;
import X.C0QQ5;
import X.C0QQO;
import X.C0QRP;
import X.C0QWV;
import X.C0QWX;
import X.C0QZ8;
import X.C0SDU;
import X.C0U81;
import X.C0WV9;
import X.C1306504xA;
import X.C1879630yu6;
import X.C1880650yvk;
import X.C298490BgC;
import X.C429360Gln;
import X.C429380Glp;
import X.C526060KdN;
import X.C674370QQm;
import X.C676230QXq;
import X.C739390Ssg;
import X.CallableC429370Glo;
import X.InterfaceC1880400yvL;
import X.InterfaceC528970Ki4;
import X.InterfaceC672920QKx;
import X.InterfaceC673550QNi;
import Y.ACListenerS53S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumOriginModeChoice;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageMixedAdapter;
import com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.AlbumComposerFlow;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import com.ss.android.ugc.aweme.album.model.ChooseMediaState;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupAlbumAbilityUnified;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedMobEventHelper;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedMobEventHelper$mobEcCommentBottomBtnClick$1;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedView;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.album.widget.SmartVideoBtn;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.property.FixTemplateLivePhotoSelect;
import com.ss.android.ugc.aweme.property.ToolsAlbumAutoFilmCloseOneKeyMv;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.moments.IMomentsService;
import com.ss.android.ugc.aweme.setting.CreateEnableLimitMaxImagesCount;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.sticker.PlDataBean;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateEditSupportAlbum;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateMaterialReorder;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateSupportLivePhoto;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS22S0401000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS60S0010000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS80S0210000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class VideoImageMixedController implements InterfaceC672920QKx {
    public final Bundle LIZ;
    public final TextView LIZIZ;
    public final FrameLayout LIZJ;
    public final boolean LIZLLL;
    public final HashMap<String, VEUtils.VEVideoFileInfo> LJ;
    public final boolean LJFF;
    public VideoImageMixedView LJI;
    public SmartVideoBtn LJII;
    public ViewGroup LJIIIIZZ;
    public View LJIIIZ;
    public VideoImageMixedBaseAdapter LJIIJ;
    public final ArrayList<MyMediaModel> LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public Drawable LJIILL;
    public Drawable LJIILLIIL;
    public String LJIIZILJ;
    public C0QO0 LJIJ;
    public InterfaceC673550QNi LJIJI;
    public int LJIJJ;
    public ArrayList<CutSameVideoImageExtraData> LJIJJLI;
    public AVMediaChooseBaseFragment LJIL;
    public AVMediaChooseBaseFragment LJJ;
    public AVMediaChooseBaseFragment LJJI;
    public AVMediaChooseBaseFragment LJJIFFI;
    public AVMediaChooseBaseFragment LJJII;
    public Function0<? extends C0QRP> LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public List<String> LJJIJ;
    public int LJJIJIIJI;
    public ChooseMediaViewModel LJJIJIIJIL;
    public AvAlbumModel LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public boolean LJJIZ;
    public ECCommentModel LJJJ;
    public LifecycleOwner LJJJI;
    public Drawable LJJJIL;
    public boolean LJJJJ;
    public final Lazy LJJJJI;
    public MediaCheckHelper LJJJJIZL;
    public AvAlbumTab LJJJJJ;
    public boolean LJJJJJL;
    public FlowControlUIAlbumBottom LJJJJL;
    public FlowControl LJJJJLI;
    public Function0<Unit> LJJJJLL;

    @Override // X.InterfaceC672920QKx
    public final List<MyMediaModel> LJIIL() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC672920QKx
    public final InterfaceC673550QNi LJIILJJIL() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC672920QKx
    public final void LJJ(final Context context, LifecycleOwner lifecycleOwner, Function0 contentViewProvider) throws Resources.NotFoundException {
        Boolean bool;
        Boolean bool2;
        VideoImageMixedBaseAdapter cutSameVideoImageMixedAdapter;
        ShortVideoContext shortVideoContext;
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        ChooseMediaViewModel chooseMediaViewModel;
        ChooseMediaViewModel chooseMediaViewModel2;
        MutableLiveData<C526060KdN> mutableLiveData;
        SmartVideoBtn smartVideoBtn;
        ArrayList<String> arrayList;
        EffectSdkExtra effectSdkExtra;
        PlDataBean pl2;
        ArrayList<String> alg;
        ArrayList<String> arrayList2;
        AvAlbumModel avAlbumModel;
        ShortVideoContext shortVideoContext2;
        AvAlbumModel avAlbumModel2;
        Boolean bool3;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentViewProvider, "contentViewProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        VideoImageMixedView videoImageMixedView = (VideoImageMixedView) contentViewProvider.invoke();
        if (videoImageMixedView == null) {
            return;
        }
        this.LJI = videoImageMixedView;
        Function0<Unit> function0 = this.LJJJJLL;
        if (function0 != null) {
            function0.invoke();
        }
        this.LJJJI = lifecycleOwner;
        VideoImageMixedView videoImageMixedView2 = null;
        if (C0QQO.LIZLLL(Integer.valueOf(this.LJIJJ)) && (((numValueOf = Integer.valueOf(this.LJIJJ)) != null && numValueOf.intValue() == 5) || C0QQO.LIZJ(Integer.valueOf(this.LJIJJ)))) {
            VideoImageMixedView videoImageMixedView3 = this.LJI;
            if (videoImageMixedView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView3 = null;
            }
            View view = videoImageMixedView3.b;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lpe).setBackgroundResource(R.drawable.__res_0x7f080bec);
        }
        if (this.LJFF) {
            VideoImageMixedView videoImageMixedView4 = this.LJI;
            if (videoImageMixedView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView4 = null;
            }
            View view2 = videoImageMixedView4.b;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lpe).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        VideoImageMixedView videoImageMixedView5 = this.LJI;
        if (videoImageMixedView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView5 = null;
        }
        videoImageMixedView5.setVisibility(0);
        VideoImageMixedView videoImageMixedView6 = this.LJI;
        if (videoImageMixedView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView6 = null;
        }
        AvAlbumModel avAlbumModel3 = this.LJJIJIL;
        videoImageMixedView6.setEnableBottomDocker(avAlbumModel3 != null ? avAlbumModel3.C2 : true);
        VideoImageMixedView videoImageMixedView7 = this.LJI;
        if (videoImageMixedView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView7 = null;
        }
        AvAlbumModel avAlbumModel4 = this.LJJIJIL;
        if (avAlbumModel4 == null || (bool = avAlbumModel4.G2) == null) {
            bool = Boolean.TRUE;
        }
        videoImageMixedView7.setEnableAlbumBottomDocker(bool);
        VideoImageMixedView videoImageMixedView8 = this.LJI;
        if (videoImageMixedView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView8 = null;
        }
        AvAlbumModel avAlbumModel5 = this.LJJIJIL;
        if (avAlbumModel5 == null || (bool2 = avAlbumModel5.H2) == null) {
            bool2 = Boolean.TRUE;
        }
        videoImageMixedView8.setEnablePreviewBottomDocker(bool2);
        AvAlbumModel avAlbumModel6 = this.LJJIJIL;
        if (avAlbumModel6 != null && (bool3 = avAlbumModel6.G2) != null) {
            boolean zBooleanValue = bool3.booleanValue();
            VideoImageMixedView videoImageMixedView9 = this.LJI;
            if (videoImageMixedView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView9 = null;
            }
            videoImageMixedView9.getMediaSelectRecyclerView().setVisibility(zBooleanValue ? 0 : 8);
        }
        if (LJJIIZI() || C0QQO.LIZJ(Integer.valueOf(this.LJIJJ))) {
            AvAlbumModel avAlbumModel7 = this.LJJIJIL;
            cutSameVideoImageMixedAdapter = new CutSameVideoImageMixedAdapter(avAlbumModel7 != null ? avAlbumModel7.z : null);
        } else if ((!this.LJJJJJL && LJJIL() && EnableGenericTemplateEditSupportAlbum.LIZ()) || LJJIIZ()) {
            AvAlbumModel avAlbumModel8 = this.LJJIJIL;
            cutSameVideoImageMixedAdapter = new PixelPlasticVideoImageMixedAdapter(avAlbumModel8 != null ? avAlbumModel8.z : null, C0WV9.LIZ(context), new ALambdaS900S0100000_16(this, 175), new ALambdaS900S0100000_16(this, 176), this.LIZ, lifecycleOwner, this.LJJIJIL);
        } else if ((!this.LJJJJJL && LJJIL()) || LJJIJIIJIL() || LJJIJIIJI()) {
            AvAlbumModel avAlbumModel9 = this.LJJIJIL;
            CutSameVideoImageMixedAdapter cutSameVideoImageMixedAdapter2 = new CutSameVideoImageMixedAdapter(avAlbumModel9 != null ? avAlbumModel9.z : null);
            cutSameVideoImageMixedAdapter2.k = LJJIJIIJIL();
            cutSameVideoImageMixedAdapter = cutSameVideoImageMixedAdapter2;
        } else {
            cutSameVideoImageMixedAdapter = new C0QOB();
        }
        this.LJIIJ = cutSameVideoImageMixedAdapter;
        VideoImageMixedView videoImageMixedView10 = this.LJI;
        if (videoImageMixedView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView10 = null;
        }
        RecyclerView mediaSelectRecyclerView = videoImageMixedView10.getMediaSelectRecyclerView();
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        mediaSelectRecyclerView.setAdapter(videoImageMixedBaseAdapter);
        VideoImageMixedView videoImageMixedView11 = this.LJI;
        if (videoImageMixedView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView11 = null;
        }
        videoImageMixedView11.getSmartVideoBtn().setVisibility(LJJJJL() ? 4 : 8);
        String string = context.getResources().getString(R.string.__res_0x7f1162e6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LJIIL = string;
        String string2 = context.getResources().getString(R.string.__res_0x7f1173ea);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.LJIILIIL = string2;
        String string3 = context.getResources().getString(R.string.__res_0x7f112236);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.LJIILJJIL = string3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060365);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060365);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618c2);
        C0QQO.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, (int) C04AB.LIZ(context, 18.0f));
        this.LJJJIL = C0QQO.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, (int) C04AB.LIZ(context, 18.0f));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060364);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060367);
        int iLIZ = (int) C04AB.LIZ(context, 10.0f);
        Drawable drawableLJJJJLL = LJJJJLL(context);
        if (drawableLJJJJLL == null) {
            drawableLJJJJLL = C0QQO.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23, iLIZ);
        }
        this.LJIILL = drawableLJJJJLL;
        this.LJIILLIIL = C0QQO.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24, iLIZ);
        if (TextUtils.isEmpty(this.LJIIZILJ)) {
            if (LJJIL() && (avAlbumModel2 = this.LJJIJIL) != null && avAlbumModel2.q == AlbumSelectState.ONLY_MULTI_PHOTO.getValue()) {
                this.LJIIZILJ = "效果仅对图片生效";
            } else if (LJJIIZI() || LJJIL()) {
                this.LJIIZILJ = C739390Ssg.LIZJ(R.string.__res_0x7f111ff4);
            } else if (this.LJIJJ == 55 || ((avAlbumModel = this.LJJIJIL) != null && (shortVideoContext2 = avAlbumModel.b) != null && shortVideoContext2.j == 1)) {
                this.LJIIZILJ = context.getString(R.string.__res_0x7f112218);
            }
        }
        VideoImageMixedView videoImageMixedView12 = this.LJI;
        if (videoImageMixedView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView12 = null;
        }
        String str = this.LJIIZILJ;
        boolean z = this.LJIJJ == 2;
        AvAlbumModel avAlbumModel10 = this.LJJIJIL;
        if (avAlbumModel10 != null && (arrayList2 = avAlbumModel10.p2) != null) {
            arrayList2.size();
        }
        videoImageMixedView12.LIZLLL(str, z, LJJIJLIJ());
        LJJJIL();
        int i = this.LJIJJ;
        if (i != 9 && i != 10) {
            C429380Glp.LIZ.getClass();
            Task.callInBackground(CallableC429370Glo.a);
        }
        if (C0QQO.LIZJ(Integer.valueOf(this.LJIJJ))) {
            boolean zLIZLLL = C0QQO.LIZLLL(Integer.valueOf(this.LJIJJ));
            AvAlbumModel avAlbumModel11 = this.LJJIJIL;
            boolean zContains = (avAlbumModel11 == null || (effectSdkExtra = avAlbumModel11.H1) == null || (pl2 = effectSdkExtra.getPl()) == null || (alg = pl2.getAlg()) == null) ? false : alg.contains("face");
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter2 = this.LJIIJ;
            if (videoImageMixedBaseAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter2 = null;
            }
            videoImageMixedBaseAdapter2.LLLLL(zLIZLLL, zLIZLLL && zContains);
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter3 = this.LJIIJ;
            if (videoImageMixedBaseAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter3 = null;
            }
            videoImageMixedBaseAdapter3.LLLLLJLJLL(this.LJJIJIIJI);
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter4 = this.LJIIJ;
            if (videoImageMixedBaseAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter4 = null;
            }
            videoImageMixedBaseAdapter4.LLLLLLLZIL(this.LJIJJLI);
            VideoImageMixedView videoImageMixedView13 = this.LJI;
            if (videoImageMixedView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView13 = null;
            }
            videoImageMixedView13.LJFF(true);
        } else if (LJJIIZI()) {
            boolean zLIZLLL2 = C0QQO.LIZLLL(Integer.valueOf(this.LJIJJ));
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter5 = this.LJIIJ;
            if (videoImageMixedBaseAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter5 = null;
            }
            videoImageMixedBaseAdapter5.LLLLL(zLIZLLL2, false);
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter6 = this.LJIIJ;
            if (videoImageMixedBaseAdapter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter6 = null;
            }
            videoImageMixedBaseAdapter6.LLLLLJLJLL(this.LJJIJIIJI);
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter7 = this.LJIIJ;
            if (videoImageMixedBaseAdapter7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter7 = null;
            }
            videoImageMixedBaseAdapter7.LLLLLLLZIL(this.LJIJJLI);
            VideoImageMixedView videoImageMixedView14 = this.LJI;
            if (videoImageMixedView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView14 = null;
            }
            videoImageMixedView14.LJFF(true);
            if (this.LJJIJLIJ) {
                VideoImageMixedView videoImageMixedView15 = this.LJI;
                if (videoImageMixedView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView15 = null;
                }
                videoImageMixedView15.LJ();
            }
        } else if (LJJIL() || LJJIJIIJI()) {
            ArrayList<CutSameVideoImageExtraData> arrayList3 = this.LJIJJLI;
            if (arrayList3 != null) {
                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter8 = this.LJIIJ;
                if (videoImageMixedBaseAdapter8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                    videoImageMixedBaseAdapter8 = null;
                }
                videoImageMixedBaseAdapter8.LLLLL(true, false);
                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter9 = this.LJIIJ;
                if (videoImageMixedBaseAdapter9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                    videoImageMixedBaseAdapter9 = null;
                }
                videoImageMixedBaseAdapter9.LLLLLJLJLL(arrayList3.size());
                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter10 = this.LJIIJ;
                if (videoImageMixedBaseAdapter10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                    videoImageMixedBaseAdapter10 = null;
                }
                videoImageMixedBaseAdapter10.LLLLLLLZIL(arrayList3);
                if (!this.LJJJJJL) {
                    VideoImageMixedView videoImageMixedView16 = this.LJI;
                    if (videoImageMixedView16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView16 = null;
                    }
                    videoImageMixedView16.LJFF(true);
                }
            }
            if (LJJIL()) {
                LJJIFFI();
            }
        } else if (LJJIJIIJIL()) {
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter11 = this.LJIIJ;
            if (videoImageMixedBaseAdapter11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter11 = null;
            }
            videoImageMixedBaseAdapter11.LLLLL(true, false);
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter12 = this.LJIIJ;
            if (videoImageMixedBaseAdapter12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter12 = null;
            }
            videoImageMixedBaseAdapter12.LLLLLJLJLL(this.LJJIJIIJI);
            VideoImageMixedView videoImageMixedView17 = this.LJI;
            if (videoImageMixedView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView17 = null;
            }
            videoImageMixedView17.LJFF(true);
        } else {
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter13 = this.LJIIJ;
            if (videoImageMixedBaseAdapter13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter13 = null;
            }
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new C0QWX(videoImageMixedBaseAdapter13));
            VideoImageMixedView videoImageMixedView18 = this.LJI;
            if (videoImageMixedView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView18 = null;
            }
            itemTouchHelper.attachToRecyclerView(videoImageMixedView18.getMediaSelectRecyclerView());
        }
        if (LJJIL()) {
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter14 = this.LJIIJ;
            if (videoImageMixedBaseAdapter14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter14 = null;
            }
            CutSameVideoImageExtraData cutSameVideoImageExtraDataLLLLLLL = videoImageMixedBaseAdapter14.LLLLLLL();
            if (cutSameVideoImageExtraDataLLLLLLL != null && cutSameVideoImageExtraDataLLLLLLL.c.length() > 0) {
                this.LJIIZILJ = cutSameVideoImageExtraDataLLLLLLL.c;
                VideoImageMixedView videoImageMixedView19 = this.LJI;
                if (videoImageMixedView19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView19 = null;
                }
                String str2 = this.LJIIZILJ;
                boolean z2 = this.LJIJJ == 2;
                AvAlbumModel avAlbumModel12 = this.LJJIJIL;
                if (avAlbumModel12 != null && (arrayList = avAlbumModel12.p2) != null) {
                    arrayList.size();
                }
                videoImageMixedView19.LIZLLL(str2, z2, LJJIJLIJ());
            }
        }
        AvAlbumModel avAlbumModel13 = this.LJJIJIL;
        Lazy lazy = AlbumExtensionKt.LIZ;
        if (AlbumExtensionKt.LJFF(avAlbumModel13)) {
            VideoImageMixedView videoImageMixedView20 = this.LJI;
            if (videoImageMixedView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView20 = null;
            }
            videoImageMixedView20.getHintTextView().setVisibility(4);
            VideoImageMixedView videoImageMixedView21 = this.LJI;
            if (videoImageMixedView21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView21 = null;
            }
            videoImageMixedView21.getSureTextView().setVisibility(8);
            VideoImageMixedView videoImageMixedView22 = this.LJI;
            if (videoImageMixedView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView22 = null;
            }
            videoImageMixedView22.getCheckBoxWrapperMultiple().setVisibility(0);
        } else if (AlbumExtensionKt.LJIILIIL(this.LJJIJIL)) {
            VideoImageMixedView videoImageMixedView23 = this.LJI;
            if (videoImageMixedView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView23 = null;
            }
            videoImageMixedView23.getHintTextView().setVisibility(8);
            VideoImageMixedView videoImageMixedView24 = this.LJI;
            if (videoImageMixedView24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView24 = null;
            }
            videoImageMixedView24.getSureTextView().setVisibility(8);
            VideoImageMixedView videoImageMixedView25 = this.LJI;
            if (videoImageMixedView25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView25 = null;
            }
            videoImageMixedView25.getCheckBoxWrapperMultiple().setVisibility(8);
        }
        AvAlbumModel avAlbumModel14 = this.LJJIJIL;
        if (avAlbumModel14 != null && AlbumExtensionKt.LJIJI(avAlbumModel14)) {
            AvAlbumModel avAlbumModel15 = this.LJJIJIL;
            Integer numValueOf2 = avAlbumModel15 != null ? Integer.valueOf(avAlbumModel15.v1) : null;
            int value = AlbumOriginModeChoice.CHOICE_ORIGIN.getValue();
            if (numValueOf2 != null && numValueOf2.intValue() == value) {
                VideoImageMixedView videoImageMixedView26 = this.LJI;
                if (videoImageMixedView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView26 = null;
                }
                videoImageMixedView26.getHintTextView().setVisibility(4);
                VideoImageMixedView videoImageMixedView27 = this.LJI;
                if (videoImageMixedView27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView27 = null;
                }
                videoImageMixedView27.getSureTextView().setVisibility(0);
                VideoImageMixedView videoImageMixedView28 = this.LJI;
                if (videoImageMixedView28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView28 = null;
                }
                videoImageMixedView28.getCheckBoxOrigin().setChecked(true);
                VideoImageMixedView videoImageMixedView29 = this.LJI;
                if (videoImageMixedView29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView29 = null;
                }
                videoImageMixedView29.getCheckBoxOrigin().setClickable(false);
                VideoImageMixedView videoImageMixedView30 = this.LJI;
                if (videoImageMixedView30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView30 = null;
                }
                videoImageMixedView30.getCheckBoxWrapperOrigin().setVisibility(0);
                VideoImageMixedView videoImageMixedView31 = this.LJI;
                if (videoImageMixedView31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView31 = null;
                }
                videoImageMixedView31.getCheckBoxWrapperOrigin().setAlpha(0.5f);
            } else {
                int value2 = AlbumOriginModeChoice.CHOICE_OPTIONAL.getValue();
                if (numValueOf2 != null && numValueOf2.intValue() == value2) {
                    VideoImageMixedView videoImageMixedView32 = this.LJI;
                    if (videoImageMixedView32 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView32 = null;
                    }
                    videoImageMixedView32.getHintTextView().setVisibility(4);
                    VideoImageMixedView videoImageMixedView33 = this.LJI;
                    if (videoImageMixedView33 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView33 = null;
                    }
                    videoImageMixedView33.getSureTextView().setVisibility(0);
                    VideoImageMixedView videoImageMixedView34 = this.LJI;
                    if (videoImageMixedView34 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView34 = null;
                    }
                    videoImageMixedView34.getCheckBoxWrapperOrigin().setVisibility(0);
                }
            }
        }
        ChooseMediaViewModel chooseMediaViewModel3 = this.LJJIJIIJIL;
        if (chooseMediaViewModel3 != null) {
            chooseMediaViewModel3.Bl1(this.LJJIIJ, this.LJJIJIIJI, this.LJIJJLI, LJJIIZI() || C0QQO.LIZJ(Integer.valueOf(this.LJIJJ)));
        }
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter15 = this.LJIIJ;
        if (videoImageMixedBaseAdapter15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter15 = null;
        }
        videoImageMixedBaseAdapter15.c = new C0QO0() { // from class: X.0QO2
            @Override // X.C0QO0
            public final void LIZJ(MyMediaModel myMediaModel) {
                MyMediaModel next;
                String fileLocalUriPath;
                MyMediaModel next2;
                String strLIZIZ;
                if (myMediaModel == null) {
                    return;
                }
                int i2 = 0;
                ShortVideoContext shortVideoContext3 = null;
                if (this.LIZ.LJJIJIIJIL() && StringExtKt.isNotNullOrEmpty(myMediaModel.w)) {
                    Iterator<MyMediaModel> it = this.LIZ.LJIIJJI.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        MyMediaModel next3 = it.next();
                        if (Intrinsics.areEqual(next3.getFileLocalUriPath(), myMediaModel.getFileLocalUriPath()) && Intrinsics.areEqual(next3.w, myMediaModel.w)) {
                            VideoImageMixedController videoImageMixedController = this.LIZ;
                            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter16 = videoImageMixedController.LJIIJ;
                            if (videoImageMixedBaseAdapter16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                                videoImageMixedBaseAdapter16 = null;
                            }
                            videoImageMixedBaseAdapter16.LLLLLL(next3);
                            if (videoImageMixedController.LJIIJJI.contains(next3)) {
                                if (next3.f != null) {
                                    r6.g--;
                                } else {
                                    next3.g--;
                                }
                            }
                            Iterator<MyMediaModel> it2 = videoImageMixedController.LJIIJJI.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (!next.isVideoType()) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            MyMediaModel myMediaModel2 = next;
                            if (myMediaModel2 != null) {
                                fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
                            } else {
                                fileLocalUriPath = null;
                            }
                            boolean zEquals = TextUtils.equals(fileLocalUriPath, next3.getFileLocalUriPath());
                            it.remove();
                            ChooseMediaViewModel chooseMediaViewModel4 = videoImageMixedController.LJJIJIIJIL;
                            if (chooseMediaViewModel4 != null) {
                                chooseMediaViewModel4.tl1(next3);
                            }
                            videoImageMixedController.LJJJJJ();
                            videoImageMixedController.LJJJIL();
                            if (videoImageMixedController.LJJJJL()) {
                                ((IMomentsService) videoImageMixedController.LJJJJI.getValue()).initOneKeySDK();
                                C674370QQm.LIZIZ(next3.getFileLocalUriPath());
                            }
                            if (zEquals && !C0QMF.LIZ()) {
                                Iterator<MyMediaModel> it3 = videoImageMixedController.LJIIJJI.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next2 = it3.next();
                                        if (!next2.isVideoType()) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                MyMediaModel myMediaModel3 = next2;
                                if (myMediaModel3 != null) {
                                    String fileLocalUriPath2 = myMediaModel3.getFileLocalUriPath();
                                    InterfaceC673550QNi interfaceC673550QNi = videoImageMixedController.LJIJI;
                                    if (interfaceC673550QNi != null) {
                                        strLIZIZ = interfaceC673550QNi.LIZIZ();
                                    } else {
                                        strLIZIZ = null;
                                    }
                                    C0SDU.LJIIJJI(myMediaModel3, fileLocalUriPath2, strLIZIZ, true, false);
                                }
                            }
                            videoImageMixedController.LJJJJZ();
                            AvAlbumModel avAlbumModel16 = videoImageMixedController.LJJIJIL;
                            if (avAlbumModel16 != null) {
                                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter17 = videoImageMixedController.LJIIJ;
                                if (videoImageMixedBaseAdapter17 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                                    videoImageMixedBaseAdapter17 = null;
                                }
                                avAlbumModel16.P4 = videoImageMixedBaseAdapter17.LLLLLLJ();
                            }
                            videoImageMixedController.LJJIII();
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LIZ.LJIL;
                            if (aVMediaChooseBaseFragment != null) {
                                aVMediaChooseBaseFragment.VV(next3);
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LIZ.LJJ;
                            if (aVMediaChooseBaseFragment2 != null) {
                                aVMediaChooseBaseFragment2.VV(next3);
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LIZ.LJJI;
                            if (aVMediaChooseBaseFragment3 != null) {
                                aVMediaChooseBaseFragment3.VV(next3);
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LIZ.LJJIFFI;
                            if (aVMediaChooseBaseFragment4 != null) {
                                aVMediaChooseBaseFragment4.VV(next3);
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment5 = this.LIZ.LJJII;
                            if (aVMediaChooseBaseFragment5 != null) {
                                aVMediaChooseBaseFragment5.VV(next3);
                            }
                            C0QRP c0qrpInvoke = this.LIZ.LJJIII.invoke();
                            if (c0qrpInvoke != null) {
                                c0qrpInvoke.aq0(next3, false);
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment6 = this.LIZ.LJIL;
                            if (aVMediaChooseBaseFragment6 != null) {
                                aVMediaChooseBaseFragment6.GV();
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment7 = this.LIZ.LJJ;
                            if (aVMediaChooseBaseFragment7 != null) {
                                aVMediaChooseBaseFragment7.GV();
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment8 = this.LIZ.LJJI;
                            if (aVMediaChooseBaseFragment8 != null) {
                                aVMediaChooseBaseFragment8.GV();
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment9 = this.LIZ.LJJIFFI;
                            if (aVMediaChooseBaseFragment9 != null) {
                                aVMediaChooseBaseFragment9.GV();
                            }
                            AVMediaChooseBaseFragment aVMediaChooseBaseFragment10 = this.LIZ.LJJII;
                            if (aVMediaChooseBaseFragment10 != null) {
                                aVMediaChooseBaseFragment10.GV();
                            }
                            C0QRP c0qrpInvoke2 = this.LIZ.LJJIII.invoke();
                            if (c0qrpInvoke2 != null) {
                                c0qrpInvoke2.SU0();
                            }
                            C0QO0 c0qo0 = this.LIZ.LJIJ;
                            if (c0qo0 != null) {
                                c0qo0.LIZJ(next3);
                            }
                        }
                    }
                    return;
                }
                Iterator<MyMediaModel> it4 = this.LIZ.LJIIJJI.iterator();
                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                int i3 = 1;
                while (it4.hasNext()) {
                    MyMediaModel next4 = it4.next();
                    if (Intrinsics.areEqual(myMediaModel.getFileLocalUriPath(), next4.getFileLocalUriPath()) && TextUtils.equals(myMediaModel.LIZIZ(), next4.LIZIZ())) {
                        next4.b = -1;
                    } else {
                        next4.b = i3;
                        i3++;
                    }
                }
                this.LIZ.LJJJJZI(myMediaModel);
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment11 = this.LIZ.LJIL;
                if (aVMediaChooseBaseFragment11 != null) {
                    aVMediaChooseBaseFragment11.VV(myMediaModel);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment12 = this.LIZ.LJJ;
                if (aVMediaChooseBaseFragment12 != null) {
                    aVMediaChooseBaseFragment12.VV(myMediaModel);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment13 = this.LIZ.LJJI;
                if (aVMediaChooseBaseFragment13 != null) {
                    aVMediaChooseBaseFragment13.VV(myMediaModel);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment14 = this.LIZ.LJJIFFI;
                if (aVMediaChooseBaseFragment14 != null) {
                    aVMediaChooseBaseFragment14.VV(myMediaModel);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment15 = this.LIZ.LJJII;
                if (aVMediaChooseBaseFragment15 != null) {
                    aVMediaChooseBaseFragment15.VV(myMediaModel);
                }
                C0QRP c0qrpInvoke3 = this.LIZ.LJJIII.invoke();
                if (c0qrpInvoke3 != null) {
                    c0qrpInvoke3.aq0(myMediaModel, false);
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment16 = this.LIZ.LJIL;
                if (aVMediaChooseBaseFragment16 != null) {
                    aVMediaChooseBaseFragment16.GV();
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment17 = this.LIZ.LJJ;
                if (aVMediaChooseBaseFragment17 != null) {
                    aVMediaChooseBaseFragment17.GV();
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment18 = this.LIZ.LJJI;
                if (aVMediaChooseBaseFragment18 != null) {
                    aVMediaChooseBaseFragment18.GV();
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment19 = this.LIZ.LJJIFFI;
                if (aVMediaChooseBaseFragment19 != null) {
                    aVMediaChooseBaseFragment19.GV();
                }
                AVMediaChooseBaseFragment aVMediaChooseBaseFragment20 = this.LIZ.LJJII;
                if (aVMediaChooseBaseFragment20 != null) {
                    aVMediaChooseBaseFragment20.GV();
                }
                C0QRP c0qrpInvoke4 = this.LIZ.LJJIII.invoke();
                if (c0qrpInvoke4 != null) {
                    c0qrpInvoke4.SU0();
                }
                C0QO0 c0qo02 = this.LIZ.LJIJ;
                if (c0qo02 != null) {
                    c0qo02.LIZJ(myMediaModel);
                }
                myMediaModel.isVideoType();
                VideoImageMixedMobEventHelper.LIZIZ(Boolean.FALSE, "click_delete", this.LIZ.LJJIJIL);
                VideoImageMixedController videoImageMixedController2 = this.LIZ;
                AvAlbumModel avAlbumModel17 = videoImageMixedController2.LJJIJIL;
                if (avAlbumModel17 != null && avAlbumModel17.a == 39) {
                    ArrayList<MyMediaModel> arrayList4 = videoImageMixedController2.LJIIJJI;
                    if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                        Iterator<MyMediaModel> it5 = arrayList4.iterator();
                        while (it5.hasNext()) {
                            if ((!it5.next().isVideoType()) && (i2 = i2 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    AvAlbumModel avAlbumModel18 = this.LIZ.LJJIJIL;
                    if (avAlbumModel18 != null) {
                        shortVideoContext3 = avAlbumModel18.b;
                    }
                    VideoImageMixedMobEventHelper.LIZJ(shortVideoContext3, i2);
                }
            }

            @Override // X.C0QO0
            public final void LIZ(int i2, int i3) {
                this.LIZ.LJJJJLI(i2, i3, false);
            }

            @Override // X.C0QO0
            public final void LIZIZ(MyMediaModel myMediaModel, View view3) {
                C0QO0 c0qo0 = this.LIZ.LJIJ;
                if (c0qo0 != null) {
                    c0qo0.LIZIZ(myMediaModel, view3);
                }
                if (myMediaModel != null) {
                    CreativeMonitorExperiment.LJII("edit_clip_preview", new ALambdaS26S0010000_16(myMediaModel.isVideoType(), 12));
                }
            }
        };
        VideoImageMixedView videoImageMixedView35 = this.LJI;
        if (videoImageMixedView35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView35 = null;
        }
        TextView ecCommentGoToEditTv = videoImageMixedView35.getEcCommentGoToEditTv();
        if (ecCommentGoToEditTv != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ecCommentGoToEditTv, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0QNf
                {
                    super(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 2);
                }

                /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x00f3  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x00fd  */
                @Override // X.AbstractViewOnClickListenerC1395280mIt
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.view.View r10) {
                    /*
                        Method dump skipped, instructions count: 273
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C673520QNf.LIZ(android.view.View):void");
                }
            });
        }
        VideoImageMixedView videoImageMixedView36 = this.LJI;
        if (videoImageMixedView36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView36 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoImageMixedView36.getSureTextView(), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0QNe
            {
                super(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                String uiTag;
                AlbumComposerFlow albumComposerFlow;
                int i2;
                String str3;
                String key;
                Intrinsics.checkNotNullParameter(v, "v");
                FlowControl flowControl = this.f.LJJJJLI;
                if (flowControl != null && !Intrinsics.areEqual(flowControl.getUiTag(), "AdvEditFlowControl")) {
                    FlowControl flowControl2 = this.f.LJJJJLI;
                    if (flowControl2 != null) {
                        uiTag = flowControl2.getUiTag();
                    } else {
                        uiTag = null;
                    }
                    if (Intrinsics.areEqual(uiTag, "ECCommentFlowControlUIAlbum")) {
                        ArrayList<MyMediaModel> arrayList4 = this.f.LJIIJJI;
                        if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                            i2 = 0;
                        } else {
                            Iterator<MyMediaModel> it = arrayList4.iterator();
                            i2 = 0;
                            while (it.hasNext()) {
                                if (it.next().isVideoType() && (i2 = i2 + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        int size = this.f.LJIIJJI.size() - i2;
                        VideoImageMixedController videoImageMixedController = this.f;
                        AvAlbumModel avAlbumModel16 = videoImageMixedController.LJJIJIL;
                        if (avAlbumModel16 == null || (str3 = avAlbumModel16.c) == null) {
                            str3 = "";
                        }
                        AvAlbumTab avAlbumTab = videoImageMixedController.LJJJJJ;
                        if (avAlbumTab == null || (key = avAlbumTab.getKey()) == null) {
                            key = UGCMonitor.TYPE_PHOTO;
                        }
                        CreativeMonitorExperiment.LJII("product_comment_album_bottom_button_click", new VideoImageMixedMobEventHelper$mobEcCommentBottomBtnClick$1(false, str3, key, size, i2));
                    }
                    VideoImageMixedController videoImageMixedController2 = this.f;
                    AvAlbumModel avAlbumModel17 = videoImageMixedController2.LJJIJIL;
                    if (avAlbumModel17 != null && (albumComposerFlow = avAlbumModel17.d5) != null) {
                        FlowControl flowControl3 = videoImageMixedController2.LJJJJLI;
                        Intrinsics.checkNotNull(flowControl3);
                        if (albumComposerFlow.processFlow(flowControl3)) {
                            return;
                        }
                    }
                    this.f.LJJIZ(v);
                    return;
                }
                this.f.LJJIZ(v);
            }
        });
        VideoImageMixedView videoImageMixedView37 = this.LJI;
        if (videoImageMixedView37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView37 = null;
        }
        C05U6.LIZ(videoImageMixedView37.getSureTextView());
        VideoImageMixedView videoImageMixedView38 = this.LJI;
        if (videoImageMixedView38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView38 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoImageMixedView38.getSmartVideoBtn(), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0QNl
            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (((ArrayList) this.f.LJJIIJ()).size() > 30) {
                    CreativeStyleToastFactory.LIZJ(C0WV9.LIZ(context), C739390Ssg.LIZJ(R.string.__res_0x7f112233));
                    return;
                }
                List<MyMediaModel> listLJJIIJ = this.f.LJJIIJ();
                if (!(listLJJIIJ instanceof Collection) || !listLJJIIJ.isEmpty()) {
                    for (MyMediaModel myMediaModel : listLJJIIJ) {
                        if (myMediaModel.isVideoType() && myMediaModel.getDuration() > 600000) {
                            CreativeStyleToastFactory.LIZJ(C0WV9.LIZ(context), C739390Ssg.LIZJ(R.string.__res_0x7f112232));
                            return;
                        }
                    }
                }
                VideoImageMixedController videoImageMixedController = this.f;
                InterfaceC673550QNi interfaceC673550QNi = videoImageMixedController.LJIJI;
                if (interfaceC673550QNi == null) {
                    return;
                }
                interfaceC673550QNi.LIZ("selected", videoImageMixedController.LJJIIJ());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1100, 2);
            }
        });
        VideoImageMixedView videoImageMixedView39 = this.LJI;
        if (videoImageMixedView39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView39 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoImageMixedView39.getNoteBtn(), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0QNw
            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                boolean z3;
                ShortVideoContext shortVideoContext3;
                boolean z4;
                ShortVideoContext shortVideoContext4;
                Intrinsics.checkNotNullParameter(v, "v");
                if (CreateEnableLimitMaxImagesCount.INSTANCE.open()) {
                    VideoImageMixedView videoImageMixedView40 = this.f.LJI;
                    DmtTextView dmtTextView = null;
                    if (videoImageMixedView40 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView40 = null;
                    }
                    DmtTextView dmtTextView2 = videoImageMixedView40.i;
                    if (dmtTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
                    } else {
                        dmtTextView = dmtTextView2;
                    }
                    if (dmtTextView.getAlpha() != 1.0f) {
                        AvAlbumModel avAlbumModel16 = this.f.LJJIJIL;
                        if (avAlbumModel16 != null && (shortVideoContext4 = avAlbumModel16.b) != null) {
                            z4 = shortVideoContext4.b5;
                        } else {
                            z4 = false;
                        }
                        AvAlbumMobUtilsKt.LJI(avAlbumModel16, z4, true);
                        Activity activityLIZ = C0WV9.LIZ(context);
                        String string4 = v.getContext().getString(R.string.__res_0x7f112239);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        String str3 = String.format(string4, Arrays.copyOf(new Object[]{Integer.valueOf(CreateEnableLimitMaxImagesCount.getValue())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        CreativeStyleToastFactory.LIZJ(activityLIZ, str3);
                        return;
                    }
                }
                AvAlbumModel avAlbumModel17 = this.f.LJJIJIL;
                if (avAlbumModel17 != null && (shortVideoContext3 = avAlbumModel17.b) != null) {
                    z3 = shortVideoContext3.b5;
                } else {
                    z3 = false;
                }
                AvAlbumMobUtilsKt.LJI(avAlbumModel17, z3, false);
                VideoImageMixedController videoImageMixedController = this.f;
                InterfaceC673550QNi interfaceC673550QNi = videoImageMixedController.LJIJI;
                if (interfaceC673550QNi == null) {
                    return;
                }
                interfaceC673550QNi.LJ(videoImageMixedController.LJJIIJ());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0, 3);
            }
        });
        VideoImageMixedView videoImageMixedView40 = this.LJI;
        if (videoImageMixedView40 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView40 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoImageMixedView40.getCheckBoxWrapperMultiple(), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0QO4
            {
                super(1100, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                VideoImageMixedView videoImageMixedView41 = this.f.LJI;
                VideoImageMixedView videoImageMixedView42 = null;
                if (videoImageMixedView41 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView41 = null;
                }
                CheckBox checkBoxMultiple = videoImageMixedView41.getCheckBoxMultiple();
                VideoImageMixedView videoImageMixedView43 = this.f.LJI;
                if (videoImageMixedView43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                } else {
                    videoImageMixedView42 = videoImageMixedView43;
                }
                checkBoxMultiple.setChecked(!videoImageMixedView42.getCheckBoxMultiple().isChecked());
            }
        });
        VideoImageMixedView videoImageMixedView41 = this.LJI;
        if (videoImageMixedView41 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView41 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoImageMixedView41.getTemplateTextView(), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0QNg
            {
                super(1100, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC673550QNi interfaceC673550QNi = this.f.LJIJI;
                if (interfaceC673550QNi != null) {
                    interfaceC673550QNi.LIZJ();
                }
                CreativeMonitorExperiment.LJII("mv_entrance_click", AFLambdaS371S0000000_16.get$arr$(74));
            }
        });
        VideoImageMixedView videoImageMixedView42 = this.LJI;
        if (videoImageMixedView42 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView42 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(videoImageMixedView42.getCheckBoxMultiple(), new CompoundButton.OnCheckedChangeListener() { // from class: X.0QO5
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                if (!z3) {
                    C0QQO.LJ = "single_select";
                } else if (!Intrinsics.areEqual(C0QQO.LJ, "long_press")) {
                    C0QQO.LJ = "multi_select";
                }
                this.a.LJJIIJZLJL(z3);
            }
        });
        VideoImageMixedView videoImageMixedView43 = this.LJI;
        if (videoImageMixedView43 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView43 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoImageMixedView43.getCheckBoxWrapperOrigin(), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0QO3
            {
                super(1100, 2);
            }

            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                AvAlbumModel avAlbumModel16 = this.f.LJJIJIL;
                if (avAlbumModel16 != null && avAlbumModel16.v1 == AlbumOriginModeChoice.CHOICE_ORIGIN.getValue()) {
                    return;
                }
                VideoImageMixedView videoImageMixedView44 = this.f.LJI;
                VideoImageMixedView videoImageMixedView45 = null;
                if (videoImageMixedView44 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView44 = null;
                }
                CheckBox checkBoxOrigin = videoImageMixedView44.getCheckBoxOrigin();
                VideoImageMixedView videoImageMixedView46 = this.f.LJI;
                if (videoImageMixedView46 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                } else {
                    videoImageMixedView45 = videoImageMixedView46;
                }
                checkBoxOrigin.setChecked(true ^ videoImageMixedView45.getCheckBoxOrigin().isChecked());
            }
        });
        if (LJJIJIL()) {
            VideoImageMixedView videoImageMixedView44 = this.LJI;
            if (videoImageMixedView44 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView44 = null;
            }
            videoImageMixedView44.getSmartVideoBtn().setVisibility(0);
            VideoImageMixedView videoImageMixedView45 = this.LJI;
            if (videoImageMixedView45 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView45 = null;
            }
            ViewGroup.LayoutParams layoutParams = videoImageMixedView45.getSmartVideoBtn().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.setMarginEnd(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZLLL(), marginLayoutParams);
            VideoImageMixedView videoImageMixedView46 = this.LJI;
            if (videoImageMixedView46 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView46 = null;
            }
            videoImageMixedView46.setSmartVideoBtnEnable(false);
            VideoImageMixedView videoImageMixedView47 = this.LJI;
            if (videoImageMixedView47 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView47 = null;
            }
            videoImageMixedView47.getSureTextView().setVisibility(8);
            VideoImageMixedView videoImageMixedView48 = this.LJI;
            if (videoImageMixedView48 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView48 = null;
            }
            videoImageMixedView48.getCheckBoxWrapperMultiple().setVisibility(8);
            VideoImageMixedView videoImageMixedView49 = this.LJI;
            if (videoImageMixedView49 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView49 = null;
            }
            videoImageMixedView49.getCheckBoxMultiple().setChecked(true);
            VideoImageMixedView videoImageMixedView50 = this.LJI;
            if (videoImageMixedView50 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView50 = null;
            }
            View smartVideoBtn2 = videoImageMixedView50.getSmartVideoBtn();
            if ((smartVideoBtn2 instanceof SmartVideoBtn) && (smartVideoBtn = (SmartVideoBtn) smartVideoBtn2) != null) {
                smartVideoBtn.LJFF();
            }
            AvAlbumModel avAlbumModel16 = this.LJJIJIL;
            CreativeMonitorExperiment.LJII("ai_upload_icon_show", new ALambdaS67S1000000_16(avAlbumModel16 != null ? avAlbumModel16.E : null, 3));
        }
        if (LJJIJL()) {
            AvAlbumModel avAlbumModel17 = this.LJJIJIL;
            CreativeMonitorExperiment.LJII("ai_upload_icon_show", new ALambdaS67S1000000_16(avAlbumModel17 != null ? avAlbumModel17.E : null, 3));
        }
        if (LJJIJL()) {
            VideoImageMixedView videoImageMixedView51 = this.LJI;
            if (videoImageMixedView51 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView51 = null;
            }
            videoImageMixedView51.getSmartVideoBtn().setVisibility(8);
            VideoImageMixedView videoImageMixedView52 = this.LJI;
            if (videoImageMixedView52 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView52 = null;
            }
            videoImageMixedView52.setSmartVideoBtnEnable(false);
            VideoImageMixedView videoImageMixedView53 = this.LJI;
            if (videoImageMixedView53 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView53 = null;
            }
            videoImageMixedView53.getSureTextView().setVisibility(8);
            VideoImageMixedView videoImageMixedView54 = this.LJI;
            if (videoImageMixedView54 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView54 = null;
            }
            videoImageMixedView54.getCheckBoxWrapperMultiple().setVisibility(8);
            VideoImageMixedView videoImageMixedView55 = this.LJI;
            if (videoImageMixedView55 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView55 = null;
            }
            videoImageMixedView55.getHintTextView().setVisibility(8);
            VideoImageMixedView videoImageMixedView56 = this.LJI;
            if (videoImageMixedView56 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView56 = null;
            }
            videoImageMixedView56.getCheckBoxMultiple().setVisibility(8);
        }
        if (C0QQO.LJI(this.LJIJJ)) {
            VideoImageMixedView videoImageMixedView57 = this.LJI;
            if (videoImageMixedView57 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView57 = null;
            }
            videoImageMixedView57.getCheckBoxMultiple().setChecked(C0QO7.LIZ.getBoolean("switch_multi_select_state", false));
        }
        ChooseMediaViewModel chooseMediaViewModel4 = this.LJJIJIIJIL;
        if (chooseMediaViewModel4 != null && (mutableLiveData = chooseMediaViewModel4.n) != null) {
            mutableLiveData.observe(lifecycleOwner, new C1306504xA(new ALambdaS900S0100000_16(this, 172)));
        }
        if (AlbumChangeLivePhotoState.LIZ() && (chooseMediaViewModel2 = this.LJJIJIIJIL) != null) {
            chooseMediaViewModel2.Zk1(lifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController$init$17
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getChangeLivePhotoState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 173));
        }
        if (EnableGenericTemplateSupportLivePhoto.LIZ() && (chooseMediaViewModel = this.LJJIJIIJIL) != null) {
            chooseMediaViewModel.Zk1(lifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController$init$19
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ChooseMediaState) obj).getChangeSlotLivePhotoState();
                }
            }, new SubscriptionConfig(), new ALambdaS900S0100000_16(this, 174));
        }
        AvAlbumModel avAlbumModel18 = this.LJJIJIL;
        if ((avAlbumModel18 != null && AlbumExtensionKt.LIZJ(avAlbumModel18)) || (MaterialFollowupAlbumAbilityUnified.LIZ() && (LJJIL() || LJJIJIIJIL() || LJJIJIIJI()))) {
            VideoImageMixedView videoImageMixedView58 = this.LJI;
            if (videoImageMixedView58 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView58 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = videoImageMixedView58.getSureTextView().getLayoutParams();
            layoutParams2.width = (int) C04AB.LIZ(context, 118.0f);
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) C04AB.LIZ(context, 3.0f);
            }
            VideoImageMixedView videoImageMixedView59 = this.LJI;
            if (videoImageMixedView59 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            } else {
                videoImageMixedView2 = videoImageMixedView59;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoImageMixedView2.getSureTextView(), layoutParams2);
        }
        this.LJJJJ = Intrinsics.areEqual(C0QQO.LJ, "multi_select");
        AvAlbumModel avAlbumModel19 = this.LJJIJIL;
        if (avAlbumModel19 == null || (shortVideoContext = avAlbumModel19.b) == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageAlbum = featureConfig.getPageAlbum()) == null || (feature = pageAlbum.getFeature()) == null) {
            return;
        }
        if (Intrinsics.areEqual(feature.getShowMultiSelectContainer(), Boolean.TRUE)) {
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            TextView textView = this.LIZIZ;
            if (textView != null) {
                textView.setVisibility(0);
            }
            Boolean initMultiSelect = feature.getInitMultiSelect();
            if (initMultiSelect != null) {
                this.LJJJJ = initMultiSelect.booleanValue();
            }
        }
        if (this.LIZJ != null) {
            if (this.LJJJJ) {
                C0QQO.LJ = "multi_select";
            } else {
                C0QQO.LJ = "single_select";
            }
            LJJIIJZLJL(this.LJJJJ);
            LJJJLIIL(this.LJJJJ);
        }
        FrameLayout frameLayout2 = this.LIZJ;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS53S0100000_16(this, 36));
        }
    }

    @Override // X.InterfaceC672920QKx
    public final View LJI() {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            return null;
        }
        return videoImageMixedView;
    }

    @Override // X.InterfaceC672920QKx
    public final List<MyMediaModel> LJIIZILJ() {
        return LJJIIJ();
    }

    public final boolean LJJIJIIJI() {
        return ExtensionKt.LIZLLL(this.LJIJJ);
    }

    public final boolean LJJIL() {
        return ExtensionKt.LJIIIIZZ(this.LJIJJ);
    }

    @Override // X.InterfaceC672920QKx
    public final View LIZLLL() {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        return videoImageMixedView.getSmartVideoBtn();
    }

    @Override // X.InterfaceC672920QKx
    public final CutSameVideoImageExtraData LJII() {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        return videoImageMixedBaseAdapter.LLLLLLL();
    }

    @Override // X.InterfaceC672920QKx
    public final DuxCheckBox LJIILL() {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        return videoImageMixedView.getCustomCheckBoxOrigin();
    }

    @Override // X.InterfaceC672920QKx
    public final View LJIILLIIL() {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        return videoImageMixedView.getNoteBtn();
    }

    @Override // X.InterfaceC672920QKx
    public final VideoImageMixedBaseAdapter LJIJ() {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            return null;
        }
        return videoImageMixedBaseAdapter;
    }

    public final boolean LJJIIZI() {
        if (this.LJIJJ == 5) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIIJIL() {
        if (this.LJIJJ == 56) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIL() {
        if (this.LJIJJ == 14) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJL() {
        if (this.LJIJJ == 21) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC672920QKx
    public final CheckBox getCheckBoxOrigin() {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        return videoImageMixedView.getCheckBoxOrigin();
    }

    @Override // X.InterfaceC672920QKx
    public final View getSureTextView() {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        return videoImageMixedView.getSureTextView();
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIL() {
        VideoImageMixedView videoImageMixedView = this.LJI;
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = null;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter2 = this.LJIIJ;
        if (videoImageMixedBaseAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
        } else {
            videoImageMixedBaseAdapter = videoImageMixedBaseAdapter2;
        }
        videoImageMixedView.LIZIZ(videoImageMixedBaseAdapter.LLLLLLJ());
    }

    public final int LJJIII() {
        int size = (this.LJJIJIIJI - this.LJIIJJI.size()) - this.LJJIJ.size();
        if (size < 0) {
            return 0;
        }
        return size;
    }

    public final void LJJJJJ() {
        Iterator<MyMediaModel> it = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 1;
        while (it.hasNext()) {
            it.next().b = i;
            i++;
        }
    }

    @Override // X.InterfaceC672920QKx
    public final View LJ() {
        VideoImageMixedView videoImageMixedView;
        if (!LJJIIZI() || (videoImageMixedView = this.LJI) == null || this.LJIIJ == null) {
            return null;
        }
        RecyclerView mediaSelectRecyclerView = videoImageMixedView.getMediaSelectRecyclerView();
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = mediaSelectRecyclerView.findViewHolderForAdapterPosition(videoImageMixedBaseAdapter.LLLLLLJ());
        if (viewHolderFindViewHolderForAdapterPosition == null) {
            return null;
        }
        return viewHolderFindViewHolderForAdapterPosition.itemView;
    }

    public final List<MyMediaModel> LJJIIJ() {
        if (!LJJIIZI() && !C0QQO.LIZJ(Integer.valueOf(this.LJIJJ)) && !LJJIL() && !LJJIJIIJIL() && !LJJIJIIJI()) {
            return this.LJIIJJI;
        }
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        return videoImageMixedBaseAdapter.LLLLLLLLL();
    }

    public final boolean LJJIIZ() {
        ArrayList<CutSameVideoImageExtraData> arrayList = this.LJIJJLI;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<CutSameVideoImageExtraData> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().e) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJJIJ() {
        String enterFrom;
        ShortVideoContext shortVideoContext;
        Creation creation;
        BizData bizData;
        AvAlbumModel avAlbumModel = this.LJJIJIL;
        if (avAlbumModel != null && (shortVideoContext = avAlbumModel.b) != null && (creation = shortVideoContext.U6) != null && (bizData = creation.getBizData()) != null) {
            enterFrom = bizData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (!Intrinsics.areEqual(enterFrom, "comment_video_page") && !Intrinsics.areEqual(enterFrom, "add_comment_video_page")) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJLIJ() {
        ShortVideoContext shortVideoContext;
        AvAlbumModel avAlbumModel = this.LJJIJIL;
        if (avAlbumModel == null || (shortVideoContext = avAlbumModel.b) == null) {
            return false;
        }
        int i = shortVideoContext.X4 / 1000;
        if (avAlbumModel.q != AlbumSelectState.ONLY_MULTI_PHOTO.getValue()) {
            return false;
        }
        if (i != 110 && i != 112) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedView r0 = r6.LJI
            if (r0 == 0) goto L34
            androidx.recyclerview.widget.RecyclerView r5 = r0.getMediaSelectRecyclerView()
            int r4 = r5.getChildCount()
            r3 = 0
        Ld:
            if (r3 >= r4) goto L34
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r3)
            if (r0 == 0) goto L2f
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r5.getChildViewHolder(r0)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter$VideoImageMixedBaseViewHolder r2 = (com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder) r2
            if (r2 == 0) goto L2f
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r2.n
            if (r0 == 0) goto L32
            boolean r1 = r0.isLivePhotoType()
            r0 = 1
            if (r1 != r0) goto L32
        L2c:
            r2.k2(r0)
        L2f:
            int r3 = r3 + 1
            goto Ld
        L32:
            r0 = 0
            goto L2c
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController.LJJJJJL():void");
    }

    public final boolean LJJJJL() {
        String str;
        AvAlbumModel avAlbumModel;
        ShortVideoContext shortVideoContext;
        if (C0QQO.LJII(this.LJIJJ, this.LIZLLL) || this.LJIJJ == 14) {
            AvAlbumModel avAlbumModel2 = this.LJJIJIL;
            if (avAlbumModel2 != null) {
                str = avAlbumModel2.c;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "sf_recall") && ((avAlbumModel = this.LJJIJIL) == null || (shortVideoContext = avAlbumModel.b) == null || shortVideoContext.j != 1)) {
                return true;
            }
        }
        return false;
    }

    public final void LJJIFFI() {
        CutSameVideoImageMixedAdapter cutSameVideoImageMixedAdapter;
        MediaCheckHelper mediaCheckHelper;
        LifecycleOwner lifecycleOwner;
        Tarot tarotLIZLLL;
        TarotV2 tarotV2LIZLLL;
        String str;
        String str2;
        if (!((Boolean) EnableGenericTemplateMaterialReorder.LIZ.getValue()).booleanValue()) {
            return;
        }
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        VideoImageMixedView videoImageMixedView = null;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        if (!(videoImageMixedBaseAdapter instanceof CutSameVideoImageMixedAdapter) || (cutSameVideoImageMixedAdapter = (CutSameVideoImageMixedAdapter) videoImageMixedBaseAdapter) == null || (mediaCheckHelper = this.LJJJJIZL) == null || (lifecycleOwner = this.LJJJI) == null) {
            return;
        }
        String str3 = "";
        if (!EnableTarotV2.LIZ()) {
            AvAlbumModel avAlbumModel = this.LJJIJIL;
            if (avAlbumModel == null || (str2 = avAlbumModel.i) == null) {
                str2 = "";
            }
            tarotLIZLLL = C676230QXq.LIZLLL(str2);
        } else {
            tarotLIZLLL = null;
        }
        if (EnableTarotV2.LIZ()) {
            AvAlbumModel avAlbumModel2 = this.LJJIJIL;
            if (avAlbumModel2 != null && (str = avAlbumModel2.i) != null) {
                str3 = str;
            }
            tarotV2LIZLLL = C0QZ8.LIZLLL(str3);
        } else {
            tarotV2LIZLLL = null;
        }
        VideoImageMixedView videoImageMixedView2 = this.LJI;
        if (videoImageMixedView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
        } else {
            videoImageMixedView = videoImageMixedView2;
        }
        C0QWV.LIZ(lifecycleOwner, videoImageMixedView.getMediaSelectRecyclerView(), new AlbumPageTemplateDragHandler(this, tarotLIZLLL, tarotV2LIZLLL, cutSameVideoImageMixedAdapter, mediaCheckHelper, this.LJIJJLI, this.LJJIJIL));
    }

    public final void LJJJJI() {
        AlbumSmartVideoBanCondition albumSmartVideoBanCondition;
        ShortVideoContext shortVideoContext;
        if (!LJJIJIL() && !LJJIJL()) {
            AvAlbumModel avAlbumModel = this.LJJIJIL;
            Integer numValueOf = null;
            if (avAlbumModel != null && (albumSmartVideoBanCondition = avAlbumModel.V3) != null) {
                ArrayList<MyMediaModel> arrayList = this.LJIIJJI;
                if (avAlbumModel != null) {
                    shortVideoContext = avAlbumModel.b;
                    numValueOf = Integer.valueOf(avAlbumModel.a);
                } else {
                    shortVideoContext = null;
                }
                boolean zLIZ = C0QNG.LIZ(arrayList, shortVideoContext, numValueOf);
                LJJJ(this, new ALambdaS80S0210000_16(zLIZ, albumSmartVideoBanCondition, this, 0), new ALambdaS60S0010000_16(zLIZ, 0));
                return;
            }
            LJJJJI();
            return;
        }
        LJJJ(this, AFLambdaS314S0000000_16.get$arr$(131), new ALambdaS847S0100000_16(this, 227));
    }

    public final void LJJJIL() {
        String str;
        int i;
        ShortVideoContext shortVideoContext;
        LJJJI();
        LJJJJIZL();
        LJJJJI();
        LJJJJ();
        new ALambdaS847S0100000_16(this, 226);
        VideoImageMixedView videoImageMixedView = null;
        if (this.LJIIJJI.size() == 0) {
            if (!LJJIIZI() && !C0QQO.LIZJ(Integer.valueOf(this.LJIJJ)) && !LJJIL() && !LJJIJIIJIL() && !LJJIJIIJI()) {
                VideoImageMixedView videoImageMixedView2 = this.LJI;
                if (videoImageMixedView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView2 = null;
                }
                videoImageMixedView2.LJFF(false);
            }
            if (!LJJIIZI() && !C0QQO.LIZJ(Integer.valueOf(this.LJIJJ)) && !LJJIL() && !LJJIJIL() && !LJJIJIIJIL() && !LJJIJIIJI()) {
                VideoImageMixedView videoImageMixedView3 = this.LJI;
                if (videoImageMixedView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                } else {
                    videoImageMixedView = videoImageMixedView3;
                }
                if (videoImageMixedView.getVisibility() == 0 && !LJJIJIL() && (i = this.LJIJJ) != 52 && i != 55) {
                    AvAlbumModel avAlbumModel = this.LJJIJIL;
                    if (avAlbumModel != null && (shortVideoContext = avAlbumModel.b) != null && shortVideoContext.j == 1) {
                        return;
                    }
                    setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        VideoImageMixedView videoImageMixedView4 = this.LJI;
        if (videoImageMixedView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView4 = null;
        }
        if (videoImageMixedView4.getVisibility() == 8) {
            setVisibility(0);
            if (LJJIJ() && !this.LJJIZ) {
                this.LJJIZ = true;
                AvAlbumModel avAlbumModel2 = this.LJJIJIL;
                if (avAlbumModel2 == null || (str = avAlbumModel2.c) == null) {
                    str = "";
                }
                CreativeMonitorExperiment.LJII("product_comment_album_bottom_button_show", new ALambdaS67S1000000_16(str, 2));
            }
        }
        VideoImageMixedView videoImageMixedView5 = this.LJI;
        if (videoImageMixedView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
        } else {
            videoImageMixedView = videoImageMixedView5;
        }
        videoImageMixedView.LJFF(true);
    }

    public final void LJJJJ() {
        ShortVideoContext shortVideoContext;
        Integer numValueOf;
        float f;
        ArrayList<MyMediaModel> arrayList = this.LJIIJJI;
        AvAlbumModel avAlbumModel = this.LJJIJIL;
        DmtTextView dmtTextView = null;
        if (avAlbumModel != null) {
            shortVideoContext = avAlbumModel.b;
            numValueOf = Integer.valueOf(avAlbumModel.a);
        } else {
            shortVideoContext = null;
            numValueOf = null;
        }
        boolean zLIZ = C0QNG.LIZ(arrayList, shortVideoContext, numValueOf);
        boolean z = false;
        if (zLIZ) {
            VideoImageMixedView videoImageMixedView = this.LJI;
            if (videoImageMixedView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView = null;
            }
            if (!videoImageMixedView.LIZJ()) {
                AvAlbumMobUtilsKt.LJII(this.LJJIJIL, false);
                VideoImageMixedView videoImageMixedView2 = this.LJI;
                if (videoImageMixedView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView2 = null;
                }
                DmtTextView dmtTextView2 = videoImageMixedView2.i;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
                    dmtTextView2 = null;
                }
                dmtTextView2.setVisibility(0);
            }
            VideoImageMixedView videoImageMixedView3 = this.LJI;
            if (videoImageMixedView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView3 = null;
            }
            if (videoImageMixedView3.LIZJ()) {
                if (CreateEnableLimitMaxImagesCount.INSTANCE.open() && this.LJIIJJI.size() > CreateEnableLimitMaxImagesCount.getValue()) {
                    z = true;
                }
                VideoImageMixedView videoImageMixedView4 = this.LJI;
                if (videoImageMixedView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView4 = null;
                }
                DmtTextView dmtTextView3 = videoImageMixedView4.i;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
                } else {
                    dmtTextView = dmtTextView3;
                }
                if (z) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                dmtTextView.setAlpha(f);
                return;
            }
            return;
        }
        VideoImageMixedView videoImageMixedView5 = this.LJI;
        if (videoImageMixedView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView5 = null;
        }
        if (!videoImageMixedView5.LIZJ()) {
            return;
        }
        VideoImageMixedView videoImageMixedView6 = this.LJI;
        if (videoImageMixedView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView6 = null;
        }
        DmtTextView dmtTextView4 = videoImageMixedView6.i;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            dmtTextView4 = null;
        }
        dmtTextView4.setVisibility(8);
    }

    public final void LJJJI() {
        Object objCreateFailure;
        MyMediaModel myMediaModel;
        int i;
        String str;
        int size;
        String string;
        VideoImageMixedView videoImageMixedView = null;
        if (LJJIL()) {
            AvAlbumModel avAlbumModel = this.LJJIJIL;
            if (avAlbumModel != null && avAlbumModel.c5) {
                int size2 = this.LJIIJJI.size();
                ArrayList<CutSameVideoImageExtraData> arrayList = this.LJIJJLI;
                if (arrayList != null) {
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                if (size2 <= 0) {
                    VideoImageMixedView videoImageMixedView2 = this.LJI;
                    if (videoImageMixedView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView2 = null;
                    }
                    string = videoImageMixedView2.getContext().getString(R.string.__res_0x7f111ff4);
                } else if (size2 < this.LJJIIJ) {
                    VideoImageMixedView videoImageMixedView3 = this.LJI;
                    if (videoImageMixedView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView3 = null;
                    }
                    string = videoImageMixedView3.getContext().getString(R.string.__res_0x7f11138b, Integer.valueOf(this.LJJIIJ), Integer.valueOf(size));
                } else if (this.LJJIIJ <= size2 && size2 < size) {
                    VideoImageMixedView videoImageMixedView4 = this.LJI;
                    if (videoImageMixedView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView4 = null;
                    }
                    string = videoImageMixedView4.getContext().getString(R.string.__res_0x7f11138c, Integer.valueOf(size));
                } else {
                    VideoImageMixedView videoImageMixedView5 = this.LJI;
                    if (videoImageMixedView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                        videoImageMixedView5 = null;
                    }
                    string = videoImageMixedView5.getContext().getString(R.string.__res_0x7f11138a);
                }
                Intrinsics.checkNotNull(string);
                VideoImageMixedView videoImageMixedView6 = this.LJI;
                if (videoImageMixedView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                } else {
                    videoImageMixedView = videoImageMixedView6;
                }
                videoImageMixedView.LIZLLL(string, false, false);
                return;
            }
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
            if (videoImageMixedBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter = null;
            }
            CutSameVideoImageExtraData cutSameVideoImageExtraDataLLLLLLL = videoImageMixedBaseAdapter.LLLLLLL();
            if (cutSameVideoImageExtraDataLLLLLLL != null) {
                if (cutSameVideoImageExtraDataLLLLLLL.c.length() > 0) {
                    VideoImageMixedView videoImageMixedView7 = this.LJI;
                    if (videoImageMixedView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    } else {
                        videoImageMixedView = videoImageMixedView7;
                    }
                    videoImageMixedView.LIZLLL(cutSameVideoImageExtraDataLLLLLLL.c, false, false);
                    return;
                }
                VideoImageMixedView videoImageMixedView8 = this.LJI;
                if (videoImageMixedView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView8 = null;
                }
                VideoImageMixedView videoImageMixedView9 = this.LJI;
                if (videoImageMixedView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                } else {
                    videoImageMixedView = videoImageMixedView9;
                }
                videoImageMixedView8.LIZLLL(videoImageMixedView.getContext().getString(R.string.__res_0x7f11139c), false, false);
                return;
            }
        }
        if (this.LJIJJ != 11) {
            return;
        }
        int iIntValue = -1;
        try {
            AvAlbumModel avAlbumModel2 = this.LJJIJIL;
            if (avAlbumModel2 == null || (str = avAlbumModel2.P3) == null) {
                str = "";
            }
            objCreateFailure = Integer.valueOf(new JSONObject(str).optInt("incentive_user", -1));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ui.mix7.vid134", "refhintev", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            iIntValue = ((Number) objCreateFailure).intValue();
        }
        ArrayList<MyMediaModel> arrayList2 = this.LJIIJJI;
        if (true ^ arrayList2.isEmpty()) {
            myMediaModel = arrayList2.get(0);
        } else {
            myMediaModel = null;
        }
        Lazy lazy = AlbumExtensionKt.LIZ;
        if (iIntValue == 2) {
            if (myMediaModel != null) {
                if (myMediaModel.getWidth() < myMediaModel.getHeight()) {
                    i = R.string.__res_0x7f110528;
                } else if (myMediaModel.getDuration() < 60000) {
                    i = R.string.__res_0x7f11051e;
                } else {
                    i = R.string.__res_0x7f110522;
                }
            } else {
                i = R.string.__res_0x7f110526;
            }
        } else if (myMediaModel != null) {
            if (myMediaModel.getWidth() < myMediaModel.getHeight()) {
                i = R.string.__res_0x7f110529;
            } else if (myMediaModel.getDuration() < 60000) {
                i = R.string.__res_0x7f11051f;
            } else {
                i = R.string.__res_0x7f110523;
            }
        } else {
            i = R.string.__res_0x7f110527;
        }
        VideoImageMixedView videoImageMixedView10 = this.LJI;
        if (videoImageMixedView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView10 = null;
        }
        VideoImageMixedView videoImageMixedView11 = this.LJI;
        if (videoImageMixedView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
        } else {
            videoImageMixedView = videoImageMixedView11;
        }
        videoImageMixedView10.LIZLLL(videoImageMixedView.getContext().getString(i), false, false);
    }

    public final void LJJJJZ() {
        int i;
        boolean z;
        VideoImageMixedView videoImageMixedView = this.LJI;
        VideoImageMixedView videoImageMixedView2 = null;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        TextView ecCommentCanSelectCountTv = videoImageMixedView.getEcCommentCanSelectCountTv();
        if (ecCommentCanSelectCountTv == null) {
            return;
        }
        AvAlbumModel avAlbumModel = this.LJJIJIL;
        boolean z2 = false;
        if (avAlbumModel != null) {
            i = avAlbumModel.M;
        } else {
            i = 0;
        }
        int size = this.LJIIJJI.size();
        if (size < i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("还可选 ");
            sb.append(i - size);
            sb.append((char) 20010);
            String strRelease = StringBuilderCache.release(sb);
            ECCommentModel eCCommentModel = this.LJJJ;
            if (eCCommentModel != null && eCCommentModel.getAlbumBgWhite()) {
                ecCommentCanSelectCountTv.setText(strRelease);
            } else {
                SpannableString spannableString = new SpannableString(strRelease);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ecCommentCanSelectCountTv.getContext(), R.color.__res_0x7f06075a)), 3, strRelease.length(), 17);
                ecCommentCanSelectCountTv.setText(spannableString);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("最多选择 ");
            sb2.append(i);
            sb2.append((char) 20010);
            String strRelease2 = StringBuilderCache.release(sb2);
            ECCommentModel eCCommentModel2 = this.LJJJ;
            if (eCCommentModel2 != null && eCCommentModel2.getAlbumBgWhite()) {
                ecCommentCanSelectCountTv.setText(strRelease2);
            } else {
                SpannableString spannableString2 = new SpannableString(strRelease2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ecCommentCanSelectCountTv.getContext(), R.color.__res_0x7f06075a)), 4, strRelease2.length(), 33);
                ecCommentCanSelectCountTv.setText(spannableString2);
            }
        }
        VideoImageMixedView videoImageMixedView3 = this.LJI;
        if (videoImageMixedView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
        } else {
            videoImageMixedView2 = videoImageMixedView3;
        }
        TextView ecCommentGoToEditTv = videoImageMixedView2.getEcCommentGoToEditTv();
        if (ecCommentGoToEditTv == null) {
            return;
        }
        ArrayList<MyMediaModel> arrayList = this.LJIIJJI;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator<MyMediaModel> it = arrayList.iterator();
            while (it.hasNext()) {
                if (!it.next().isVideoType()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        ArrayList<MyMediaModel> arrayList2 = this.LJIIJJI;
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            Iterator<MyMediaModel> it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (it2.next().isVideoType()) {
                    z2 = true;
                    break;
                }
            }
        }
        if (z && z2) {
            ecCommentGoToEditTv.setAlpha(0.25f);
        } else {
            ecCommentGoToEditTv.setAlpha(1.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL() {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController.LJJJJIZL():void");
    }

    @Override // X.InterfaceC672920QKx
    public final void LJJI(ECCommentModel eCCommentModel) {
        this.LJJJ = eCCommentModel;
    }

    @Override // X.InterfaceC672920QKx
    public final boolean LIZIZ(MyMediaModel myMediaModel) {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        return videoImageMixedBaseAdapter.LLLLLJIL(myMediaModel);
    }

    @Override // X.InterfaceC672920QKx
    public final boolean LIZJ(MyMediaModel myMediaModel) {
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        return videoImageMixedBaseAdapter.LLLLLILLIL(myMediaModel);
    }

    @Override // X.InterfaceC672920QKx
    public final void LJFF(int i) {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        videoImageMixedView.LIZIZ(i);
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIJ(boolean z) {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        videoImageMixedView.setInPreview(z);
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIIZ(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        InterfaceC673550QNi interfaceC673550QNi = this.LJIJI;
        if (interfaceC673550QNi != null) {
            interfaceC673550QNi.LJ(CollectionsKt__CollectionsKt.arrayListOf(media));
        }
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIJJ(boolean z) {
        C0QQO.LJ = "long_press";
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        videoImageMixedView.getCheckBoxMultiple().setChecked(z);
    }

    @Override // X.InterfaceC672920QKx
    public final void setVisibility(int i) {
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        videoImageMixedView.setVisibility(i);
        ViewGroup viewGroup = this.LJIIIIZZ;
        if (viewGroup != null) {
            if (this.LJJIJLIJ && i == 0) {
                return;
            }
            viewGroup.setVisibility(i);
        }
    }

    @Override // X.InterfaceC672920QKx
    public final View LJIJJLI(int i) {
        View viewFindViewByPosition;
        VideoImageMixedView videoImageMixedView = this.LJI;
        if (videoImageMixedView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
            videoImageMixedView = null;
        }
        RecyclerView.LayoutManager layoutManager = videoImageMixedView.getMediaSelectRecyclerView().getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(i)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.zd_);
    }

    public final void LJJJLIIL(boolean z) {
        TextView textView = this.LIZIZ;
        String string = null;
        if (textView != null) {
            Drawable drawable = this.LJJJIL;
            if (drawable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unCheckedDrawable");
                drawable = null;
            }
            textView.setBackground(drawable);
        }
        if (z) {
            TextView textView2 = this.LIZIZ;
            if (textView2 != null) {
                Context context = textView2.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11077f);
                }
                textView2.setText(string);
                return;
            }
            return;
        }
        TextView textView3 = this.LIZIZ;
        if (textView3 == null) {
            return;
        }
        Context context2 = textView3.getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f110779);
        }
        textView3.setText(string);
    }

    public final Drawable LJJJJLL(Context context) {
        AvAlbumModel avAlbumModel;
        Integer numValueOf;
        ShortVideoContext shortVideoContext;
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        AvAlbumModel avAlbumModel2 = this.LJJIJIL;
        if (((avAlbumModel2 == null || (shortVideoContext = avAlbumModel2.b) == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageAlbum = featureConfig.getPageAlbum()) == null || (feature = pageAlbum.getFeature()) == null || (numValueOf = feature.getNextButtonBackground()) == null) && ((avAlbumModel = this.LJJIJIL) == null || (numValueOf = Integer.valueOf(avAlbumModel.k5)) == null)) || numValueOf.intValue() == -1) {
            return null;
        }
        return ContextCompat.getDrawable(context, numValueOf.intValue());
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIIJJI(final MyMediaModel myMediaModel) {
        if (myMediaModel != null) {
            if (myMediaModel.isVideoType() && myMediaModel.getDuration() < 1000) {
                CreativeStyleToastFactory.LIZJ(LIZLLL().getContext(), LIZLLL().getContext().getResources().getString(R.string.__res_0x7f11b560, 1L));
                return;
            }
            if (myMediaModel.isVideoType() && myMediaModel.getDuration() > 600000) {
                CreativeStyleToastFactory.LIZJ(LIZLLL().getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f112232));
                return;
            }
            MediaCheckHelper mediaCheckHelper = this.LJJJJIZL;
            if (mediaCheckHelper != null) {
                InterfaceC528970Ki4 interfaceC528970Ki4 = new InterfaceC528970Ki4() { // from class: X.0QNh
                    @Override // X.InterfaceC528970Ki4
                    public final void onFailure() {
                    }

                    @Override // X.InterfaceC528970Ki4
                    public final void LIZ(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                        InterfaceC673550QNi interfaceC673550QNi = this.LIZ.LJIJI;
                        if (interfaceC673550QNi != null) {
                            interfaceC673550QNi.LIZ("single", CollectionsKt__CollectionsKt.arrayListOf(myMediaModel));
                        }
                    }
                };
                if (myMediaModel.isVideoType()) {
                    mediaCheckHelper.LJFF(myMediaModel, interfaceC528970Ki4, null, null, null, true, true);
                    return;
                } else {
                    mediaCheckHelper.LIZJ(myMediaModel, interfaceC528970Ki4, true);
                    return;
                }
            }
            InterfaceC673550QNi interfaceC673550QNi = this.LJIJI;
            if (interfaceC673550QNi == null) {
                return;
            }
            interfaceC673550QNi.LIZ("single", CollectionsKt__CollectionsKt.arrayListOf(myMediaModel));
        }
    }

    @Override // X.InterfaceC672920QKx
    public final void LJIJI(VideoImageMixedConfig videoImageMixedConfig) {
        AvAlbumModel avAlbumModel;
        int i;
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment;
        LifecycleCoroutineScope lifecycleScope;
        AvAlbumModel avAlbumModel2 = videoImageMixedConfig.LJIIJ;
        if (avAlbumModel2 != null) {
            this.LJJIJIL = avAlbumModel2;
            this.LJIJJ = avAlbumModel2.a;
            this.LJJIIJ = avAlbumModel2.L;
            this.LJIIZILJ = avAlbumModel2.p1;
            int i2 = avAlbumModel2.N;
            this.LJJIIJZLJL = i2;
            this.LJJIIZ = avAlbumModel2.V;
            this.LJJIIZI = RangesKt___RangesKt.coerceAtLeast(avAlbumModel2.P, i2);
        }
        this.LJJJJJL = videoImageMixedConfig.LJIILIIL;
        this.LJIJ = videoImageMixedConfig.LIZ;
        this.LJIJI = videoImageMixedConfig.LIZIZ;
        this.LJIL = videoImageMixedConfig.LIZJ;
        this.LJJ = videoImageMixedConfig.LIZLLL;
        this.LJJI = videoImageMixedConfig.LJ;
        this.LJJIFFI = videoImageMixedConfig.LJFF;
        this.LJJII = videoImageMixedConfig.LJI;
        this.LJJIJ = videoImageMixedConfig.LJII;
        this.LJIJJLI = videoImageMixedConfig.LJIIIIZZ;
        if ((this.LJIJJ == 2 || LJJIIZI() || LJJIJIL() || LJJIJIIJI() || LJJIJL() || LJJIL() || LJJIJIIJIL()) && (avAlbumModel = this.LJJIJIL) != null) {
            i = avAlbumModel.M;
            this.LJJIJIIJI = i;
            this.LJJIJIIJIL = videoImageMixedConfig.LJIIIZ;
            this.LJJJJIZL = videoImageMixedConfig.LJIIJJI;
            this.LJJIII = videoImageMixedConfig.LJIIL;
            aVMediaChooseBaseFragment = this.LJIL;
            if (aVMediaChooseBaseFragment != null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(aVMediaChooseBaseFragment)) == null) {
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new VideoImageMixedController$setVideoImageMixedConfig$2(this, null), 2, null);
            return;
        }
        C429380Glp.LIZ.getClass();
        i = 35;
        this.LJJIJIIJI = i;
        this.LJJIJIIJIL = videoImageMixedConfig.LJIIIZ;
        this.LJJJJIZL = videoImageMixedConfig.LJIIJJI;
        this.LJJIII = videoImageMixedConfig.LJIIL;
        aVMediaChooseBaseFragment = this.LJIL;
        if (aVMediaChooseBaseFragment != null) {
        }
    }

    public final void LJJIZ(View view) {
        int i;
        if (!this.LJJIJL) {
            if (LJJIIZI()) {
                Context context = view.getContext();
                Intrinsics.checkNotNull(context);
                String string = context.getString(R.string.__res_0x7f1121ad);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.LJJIJIIJI)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                CreativeStyleToastFactory.LIZJ(view.getContext(), str);
            }
            int i2 = this.LJIJJ;
            if (i2 == 22 || i2 == 23 || i2 == 40 || i2 == 39) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNull(context2);
                String string2 = context2.getString(R.string.__res_0x7f1121ab);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(this.LJJIIJ)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                CreativeStyleToastFactory.LIZJ(view.getContext(), str2);
                return;
            }
            return;
        }
        if (!LJJIIZI() && (i = this.LJIJJ) != 2 && i != 11) {
            ArrayList<MyMediaModel> arrayList = this.LJIIJJI;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator<MyMediaModel> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (C429360Gln.LIZLLL(it.next())) {
                        InterfaceC673550QNi interfaceC673550QNi = this.LJIJI;
                        if (interfaceC673550QNi != null) {
                            interfaceC673550QNi.LIZLLL(LJJIIJ());
                        }
                        if (this.LJIIJJI.size() > 1) {
                            CreativeMonitorExperiment.LJII("multi_import_video_error", AFLambdaS371S0000000_16.get$arr$(70));
                            return;
                        }
                        return;
                    }
                }
            }
            InterfaceC673550QNi interfaceC673550QNi2 = this.LJIJI;
            if (interfaceC673550QNi2 != null) {
                interfaceC673550QNi2.LIZLLL(LJJIIJ());
                return;
            }
            return;
        }
        InterfaceC673550QNi interfaceC673550QNi3 = this.LJIJI;
        if (interfaceC673550QNi3 != null) {
            interfaceC673550QNi3.LIZLLL(LJJIIJ());
        }
    }

    public final int LJJJJZI(MyMediaModel myMediaModel) {
        MyMediaModel next;
        String fileLocalUriPath;
        MyMediaModel next2;
        if (myMediaModel == null) {
            return -1;
        }
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
        String strLIZIZ = null;
        if (videoImageMixedBaseAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            videoImageMixedBaseAdapter = null;
        }
        videoImageMixedBaseAdapter.LLLLLL(myMediaModel);
        if (this.LJIIJJI.contains(myMediaModel)) {
            if (myMediaModel.f != null) {
                r1.g--;
            } else {
                myMediaModel.g--;
            }
        }
        Iterator<MyMediaModel> it = this.LJIIJJI.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!next.isVideoType()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MyMediaModel myMediaModel2 = next;
        if (myMediaModel2 != null) {
            fileLocalUriPath = myMediaModel2.getFileLocalUriPath();
        } else {
            fileLocalUriPath = null;
        }
        boolean zEquals = TextUtils.equals(fileLocalUriPath, myMediaModel.getFileLocalUriPath());
        this.LJIIJJI.remove(myMediaModel);
        ChooseMediaViewModel chooseMediaViewModel = this.LJJIJIIJIL;
        if (chooseMediaViewModel != null) {
            chooseMediaViewModel.tl1(myMediaModel);
        }
        LJJJJJ();
        LJJJIL();
        if (LJJJJL()) {
            ((IMomentsService) this.LJJJJI.getValue()).initOneKeySDK();
            C674370QQm.LIZIZ(myMediaModel.getFileLocalUriPath());
        }
        if (zEquals && !C0QMF.LIZ()) {
            Iterator<MyMediaModel> it2 = this.LJIIJJI.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (!next2.isVideoType()) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            MyMediaModel myMediaModel3 = next2;
            if (myMediaModel3 != null) {
                String fileLocalUriPath2 = myMediaModel3.getFileLocalUriPath();
                InterfaceC673550QNi interfaceC673550QNi = this.LJIJI;
                if (interfaceC673550QNi != null) {
                    strLIZIZ = interfaceC673550QNi.LIZIZ();
                }
                C0SDU.LJIIJJI(myMediaModel3, fileLocalUriPath2, strLIZIZ, true, false);
            }
        }
        LJJJJZ();
        return LJJIII();
    }

    public final void LJJIIJZLJL(boolean z) {
        String str;
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LJIL;
        if (aVMediaChooseBaseFragment != null) {
            aVMediaChooseBaseFragment.vV(z);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJJ;
        if (aVMediaChooseBaseFragment2 != null) {
            aVMediaChooseBaseFragment2.vV(z);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LJJI;
        if (aVMediaChooseBaseFragment3 != null) {
            aVMediaChooseBaseFragment3.vV(z);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LJJIFFI;
        if (aVMediaChooseBaseFragment4 != null) {
            aVMediaChooseBaseFragment4.vV(z);
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment5 = this.LJJII;
        if (aVMediaChooseBaseFragment5 != null) {
            aVMediaChooseBaseFragment5.vV(z);
        }
        C0QRP c0qrpInvoke = this.LJJIII.invoke();
        if (c0qrpInvoke != null) {
            c0qrpInvoke.FX(z);
        }
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = null;
        VideoImageMixedView videoImageMixedView = null;
        if (z && !LJJIJIL() && !LJJIJL()) {
            VideoImageMixedView videoImageMixedView2 = this.LJI;
            if (videoImageMixedView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView2 = null;
            }
            videoImageMixedView2.getSureTextView().setVisibility(0);
            if (this.LJJJJL != null) {
                VideoImageMixedView videoImageMixedView3 = this.LJI;
                if (videoImageMixedView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                } else {
                    videoImageMixedView = videoImageMixedView3;
                }
                videoImageMixedView.getBottomContainer().setVisibility(0);
            }
        } else {
            VideoImageMixedView videoImageMixedView4 = this.LJI;
            if (videoImageMixedView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView4 = null;
            }
            videoImageMixedView4.getSureTextView().setVisibility(8);
            if (this.LJJJJL != null) {
                VideoImageMixedView videoImageMixedView5 = this.LJI;
                if (videoImageMixedView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView5 = null;
                }
                videoImageMixedView5.getBottomContainer().setVisibility(8);
            }
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter2 = this.LJIIJ;
            if (videoImageMixedBaseAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter2 = null;
            }
            if (true ^ ((ArrayList) videoImageMixedBaseAdapter2.LLLLLLLLL()).isEmpty()) {
                VideoImageMixedView videoImageMixedView6 = this.LJI;
                if (videoImageMixedView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView6 = null;
                }
                videoImageMixedView6.LJFF(false);
            }
            this.LJIIJJI.clear();
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter3 = this.LJIIJ;
            if (videoImageMixedBaseAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter3 = null;
            }
            videoImageMixedBaseAdapter3.e.clear();
            videoImageMixedBaseAdapter3.notifyDataSetChanged();
            InfiniComposer.Companion.clearFirstFrameUltraBitmap("video_image_mixed_controller_1");
            AvAlbumModel avAlbumModel = this.LJJIJIL;
            if (avAlbumModel != null && (str = avAlbumModel.i) != null) {
                if (EnableTarotV2.LIZ()) {
                    TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(str);
                    if (tarotV2LIZLLL != null) {
                        tarotV2LIZLLL.LJFF();
                    }
                } else {
                    Tarot tarotLIZLLL = C676230QXq.LIZLLL(str);
                    if (tarotLIZLLL != null) {
                        tarotLIZLLL.LJFF();
                    }
                }
            }
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter4 = this.LJIIJ;
            if (videoImageMixedBaseAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
            } else {
                videoImageMixedBaseAdapter = videoImageMixedBaseAdapter4;
            }
            videoImageMixedBaseAdapter.notifyDataSetChanged();
        }
        LJJJI();
        LJJJJIZL();
        LJJJJI();
        LJJJJ();
        new ALambdaS847S0100000_16(this, 226);
        ChooseMediaViewModel chooseMediaViewModel = this.LJJIJIIJIL;
        if (chooseMediaViewModel != null) {
            chooseMediaViewModel.cl1(z);
        }
        CreativeMonitorExperiment.LJII("change_album_mode", new ALambdaS26S0010000_16(z, 10));
        if (C0QQO.LJI(this.LJIJJ)) {
            C0QO7.LIZ.storeBoolean("switch_multi_select_state", z);
        }
        C0QO7.LIZ.storeBoolean("switch_multi_select_state_real_time", z);
    }

    @Override // X.InterfaceC672920QKx
    public final void LIZ(int i, int i2) {
        LJJJJLI(i, i2, true);
    }

    @Override // X.InterfaceC672920QKx
    public final int LJIILIIL(final MyMediaModel myMediaModel, boolean z) {
        MyMediaModel next;
        String strLIZIZ;
        String fileLocalUriPath;
        AvAlbumModel avAlbumModel;
        CKGenericTemplateModel cKGenericTemplateModel;
        List<String> listLJFF;
        String str;
        String str2;
        String str3;
        if (z) {
            if (myMediaModel != null) {
                if (!this.LJIIJJI.contains(myMediaModel)) {
                    MyMediaModel myMediaModel2 = myMediaModel.f;
                    if (myMediaModel2 != null) {
                        myMediaModel2.g++;
                    } else {
                        myMediaModel.g++;
                    }
                }
                this.LJIIJJI.add(myMediaModel);
                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
                if (videoImageMixedBaseAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                    videoImageMixedBaseAdapter = null;
                }
                final int iLLLLLLJ = videoImageMixedBaseAdapter.LLLLLLJ();
                if (EnableGenericTemplateSupportLivePhoto.LIZ() && ExtensionKt.LJIIIIZZ(this.LJIJJ) && myMediaModel.isLivePhotoType()) {
                    final ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(this, myMediaModel, 29);
                    String str4 = "";
                    if (!EnableTarotV2.LIZ()) {
                        AvAlbumModel avAlbumModel2 = this.LJJIJIL;
                        if (avAlbumModel2 != null && (str3 = avAlbumModel2.i) != null) {
                            str4 = str3;
                        }
                        VideoImageMixedView videoImageMixedView = this.LJI;
                        if (videoImageMixedView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                            videoImageMixedView = null;
                        }
                        Context context = videoImageMixedView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Integer numValueOf = Integer.valueOf(this.LJIJJ);
                        AvAlbumModel avAlbumModel3 = this.LJJIJIL;
                        if (avAlbumModel3 != null) {
                            str2 = avAlbumModel3.b4;
                        } else {
                            str2 = null;
                        }
                        Tarot tarotLIZIZ = C676230QXq.LIZIZ(str4, context, numValueOf, str2, Boolean.TRUE);
                        Uri uri = Uri.parse(myMediaModel.getFileLocalUriPath());
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        C0QQ5<C1879630yu6> c0qq5LIZJ = tarotLIZIZ.LIZJ(uri);
                        if (FixTemplateLivePhotoSelect.LIZ() && c0qq5LIZJ.hasResult()) {
                            LJJII(myMediaModel, iLLLLLLJ, c0qq5LIZJ.getResult());
                            aLambdaS541S0200000_16.invoke();
                        } else {
                            c0qq5LIZJ.LIZJ(new InterfaceC1880400yvL<C1879630yu6>() { // from class: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController$setSlotLivePhotoMode$1
                                @Override // X.InterfaceC1880400yvL
                                public final void LIZ(AbstractC1880370yvI observable) {
                                    Intrinsics.checkNotNullParameter(observable, "observable");
                                }

                                @Override // X.InterfaceC1880400yvL
                                public final void LIZJ(C0QQ5<C1879630yu6> observable) {
                                    Intrinsics.checkNotNullParameter(observable, "observable");
                                }

                                @Override // X.InterfaceC1880400yvL
                                public final void LIZLLL(AbstractC1880370yvI observable) {
                                    Intrinsics.checkNotNullParameter(observable, "observable");
                                }

                                @Override // X.InterfaceC1880400yvL
                                public final void LJ(C0QQ5<C1879630yu6> observable) {
                                    Intrinsics.checkNotNullParameter(observable, "observable");
                                }

                                @Override // X.InterfaceC1880400yvL
                                public final void LIZIZ(C0QQ5<C1879630yu6> observable) {
                                    List<PixelRequireMaterial> list;
                                    PixelRequireMaterial pixelRequireMaterial;
                                    Intrinsics.checkNotNullParameter(observable, "observable");
                                    AvAlbumModel avAlbumModel4 = this.a.LJJIJIL;
                                    if (avAlbumModel4 != null && (list = avAlbumModel4.b5) != null && (pixelRequireMaterial = (PixelRequireMaterial) CollectionsKt___CollectionsKt.getOrNull(list, iLLLLLLJ)) != null) {
                                        MyMediaModel myMediaModel3 = myMediaModel;
                                        Boolean bool = Boolean.FALSE;
                                        pixelRequireMaterial.setLiveMode(bool);
                                        myMediaModel3.d = bool;
                                    }
                                    aLambdaS541S0200000_16.invoke();
                                }

                                @Override // X.InterfaceC1880400yvL
                                public final void LJFF(C0QQ5<C1879630yu6> observable) {
                                    Intrinsics.checkNotNullParameter(observable, "observable");
                                    if (FixTemplateLivePhotoSelect.LIZ() && observable.getStatus() != 3) {
                                        return;
                                    }
                                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS22S0401000_16(this.a, myMediaModel, iLLLLLLJ, observable, aLambdaS541S0200000_16, 0));
                                }
                            });
                        }
                    } else {
                        AvAlbumModel avAlbumModel4 = this.LJJIJIL;
                        if (avAlbumModel4 != null && (str = avAlbumModel4.i) != null) {
                            str4 = str;
                        }
                        TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(str4);
                        if (tarotV2LIZLLL != null) {
                            Uri uri2 = Uri.parse(myMediaModel.getFileLocalUriPath());
                            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                            C0QQ5<C1879630yu6> c0qq5LIZJ2 = tarotV2LIZLLL.LIZJ(uri2);
                            if (FixTemplateLivePhotoSelect.LIZ() && c0qq5LIZJ2.hasResult()) {
                                LJJII(myMediaModel, iLLLLLLJ, c0qq5LIZJ2.getResult());
                                aLambdaS541S0200000_16.invoke();
                            } else {
                                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                c0qq5LIZJ2.LJFF(this.LJJJI, new InterfaceC1880400yvL<C1879630yu6>() { // from class: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController$setSlotLivePhotoMode$2
                                    @Override // X.InterfaceC1880400yvL
                                    public final void LIZ(AbstractC1880370yvI observable) {
                                        Intrinsics.checkNotNullParameter(observable, "observable");
                                    }

                                    @Override // X.InterfaceC1880400yvL
                                    public final void LIZJ(C0QQ5<C1879630yu6> observable) {
                                        Intrinsics.checkNotNullParameter(observable, "observable");
                                    }

                                    @Override // X.InterfaceC1880400yvL
                                    public final void LIZLLL(AbstractC1880370yvI observable) {
                                        Intrinsics.checkNotNullParameter(observable, "observable");
                                    }

                                    @Override // X.InterfaceC1880400yvL
                                    public final void LJ(C0QQ5<C1879630yu6> observable) {
                                        Intrinsics.checkNotNullParameter(observable, "observable");
                                    }

                                    @Override // X.InterfaceC1880400yvL
                                    public final void LIZIZ(C0QQ5<C1879630yu6> observable) {
                                        List<PixelRequireMaterial> list;
                                        PixelRequireMaterial pixelRequireMaterial;
                                        Intrinsics.checkNotNullParameter(observable, "observable");
                                        AvAlbumModel avAlbumModel5 = this.LJJIJIL;
                                        if (avAlbumModel5 != null && (list = avAlbumModel5.b5) != null && (pixelRequireMaterial = (PixelRequireMaterial) CollectionsKt___CollectionsKt.getOrNull(list, iLLLLLLJ)) != null) {
                                            MyMediaModel myMediaModel3 = myMediaModel;
                                            Boolean bool = Boolean.FALSE;
                                            pixelRequireMaterial.setLiveMode(bool);
                                            myMediaModel3.d = bool;
                                        }
                                        aLambdaS541S0200000_16.invoke();
                                    }

                                    @Override // X.InterfaceC1880400yvL
                                    public final void LJFF(C0QQ5<C1879630yu6> observable) {
                                        Intrinsics.checkNotNullParameter(observable, "observable");
                                        if (FixTemplateLivePhotoSelect.LIZ()) {
                                            if (observable.LJ(CollectionsKt__CollectionsJVMKt.listOf(TarotProcessorScene.LivePhotoDecodeProcessorScene))) {
                                                Ref.BooleanRef booleanRef2 = booleanRef;
                                                if (!booleanRef2.element) {
                                                    booleanRef2.element = true;
                                                } else {
                                                    return;
                                                }
                                            } else {
                                                return;
                                            }
                                        }
                                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS22S0401000_16(this, myMediaModel, iLLLLLLJ, observable, aLambdaS541S0200000_16, 1));
                                    }
                                });
                            }
                        }
                    }
                } else {
                    VideoImageMixedBaseAdapter videoImageMixedBaseAdapter2 = this.LJIIJ;
                    if (videoImageMixedBaseAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                        videoImageMixedBaseAdapter2 = null;
                    }
                    videoImageMixedBaseAdapter2.LLLLIL(myMediaModel);
                }
                if (LJJIJIIJIL() && (avAlbumModel = this.LJJIJIL) != null && (cKGenericTemplateModel = avAlbumModel.a5) != null && (listLJFF = C0U81.LJFF(new GenericTemplate(cKGenericTemplateModel))) != null) {
                    ArrayList arrayList = (ArrayList) listLJFF;
                    if (!arrayList.isEmpty() && iLLLLLLJ < arrayList.size() && iLLLLLLJ >= 0) {
                        Object obj = arrayList.get(iLLLLLLJ);
                        Iterator it = arrayList.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            Object next2 = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            String str5 = (String) next2;
                            if (i > iLLLLLLJ && Intrinsics.areEqual(obj, str5)) {
                                myMediaModel.w = str5;
                                MyMediaModel myMediaModelLIZJ = myMediaModel.LIZJ();
                                myMediaModelLIZJ.v = true;
                                if (!this.LJIIJJI.contains(myMediaModelLIZJ)) {
                                    MyMediaModel myMediaModel3 = myMediaModelLIZJ.f;
                                    if (myMediaModel3 != null) {
                                        myMediaModel3.g++;
                                    } else {
                                        myMediaModelLIZJ.g++;
                                    }
                                }
                                this.LJIIJJI.add(myMediaModelLIZJ);
                                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter3 = this.LJIIJ;
                                if (videoImageMixedBaseAdapter3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                                    videoImageMixedBaseAdapter3 = null;
                                }
                                videoImageMixedBaseAdapter3.LLLLJI(myMediaModelLIZJ, i);
                            }
                            i = i2;
                        }
                    }
                }
                ChooseMediaViewModel chooseMediaViewModel = this.LJJIJIIJIL;
                if (chooseMediaViewModel != null) {
                    chooseMediaViewModel.sl1(myMediaModel);
                }
                LJJJJJ();
                LJJJIL();
                VideoImageMixedView videoImageMixedView2 = this.LJI;
                if (videoImageMixedView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                    videoImageMixedView2 = null;
                }
                VideoImageMixedBaseAdapter videoImageMixedBaseAdapter4 = this.LJIIJ;
                if (videoImageMixedBaseAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                    videoImageMixedBaseAdapter4 = null;
                }
                videoImageMixedView2.LIZIZ(videoImageMixedBaseAdapter4.LLLLLLJ());
                if (LJJJJL() && !((Boolean) ToolsAlbumAutoFilmCloseOneKeyMv.LIZ.getValue()).booleanValue()) {
                    ((IMomentsService) this.LJJJJI.getValue()).initOneKeySDK();
                    C674370QQm.LIZ(C0QQO.LJIIL(myMediaModel), new ALambdaS847S0100000_16(this, 228));
                }
                C0QQO.LJ(myMediaModel, new ALambdaS489S0200000_16(myMediaModel, this, 42));
                if (!myMediaModel.isVideoType() && !C0QMF.LIZ()) {
                    Iterator<MyMediaModel> it2 = this.LJIIJJI.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (!next.isVideoType()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    MyMediaModel myMediaModel4 = next;
                    String fileLocalUriPath2 = myMediaModel.getFileLocalUriPath();
                    InterfaceC673550QNi interfaceC673550QNi = this.LJIJI;
                    if (interfaceC673550QNi != null) {
                        strLIZIZ = interfaceC673550QNi.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    if (myMediaModel4 != null) {
                        fileLocalUriPath = myMediaModel4.getFileLocalUriPath();
                    } else {
                        fileLocalUriPath = null;
                    }
                    C0SDU.LJIIJJI(myMediaModel, fileLocalUriPath2, strLIZIZ, TextUtils.equals(fileLocalUriPath, myMediaModel.getFileLocalUriPath()), false);
                }
                LJJJJZ();
                AvAlbumModel avAlbumModel5 = this.LJJIJIL;
                if (avAlbumModel5 != null) {
                    VideoImageMixedBaseAdapter videoImageMixedBaseAdapter5 = this.LJIIJ;
                    if (videoImageMixedBaseAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                        videoImageMixedBaseAdapter5 = null;
                    }
                    avAlbumModel5.P4 = videoImageMixedBaseAdapter5.LLLLLLJ();
                }
                if (LJJIII() <= 0) {
                }
            }
            return this.LJIIJJI.size();
        }
        LJJJJZI(myMediaModel);
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LJJ;
        if (aVMediaChooseBaseFragment != null) {
            aVMediaChooseBaseFragment.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJJI;
        if (aVMediaChooseBaseFragment2 != null) {
            aVMediaChooseBaseFragment2.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LJJIFFI;
        if (aVMediaChooseBaseFragment3 != null) {
            aVMediaChooseBaseFragment3.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LJJII;
        if (aVMediaChooseBaseFragment4 != null) {
            aVMediaChooseBaseFragment4.GV();
        }
        AVMediaChooseBaseFragment aVMediaChooseBaseFragment5 = this.LJIL;
        if (aVMediaChooseBaseFragment5 != null) {
            aVMediaChooseBaseFragment5.GV();
        }
        C0QRP c0qrpInvoke = this.LJJIII.invoke();
        if (c0qrpInvoke != null) {
            c0qrpInvoke.SU0();
        }
        return this.LJIIJJI.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(com.ss.android.ugc.aweme.album.model.MyMediaModel r13, int r14, X.C1879630yu6 r15) {
        /*
            r12 = this;
            r2 = 0
            if (r15 == 0) goto L6f
            X.0yu5 r0 = r15.LJI()
            if (r0 == 0) goto L6f
            X.0Rbo r0 = r0.LJII
            if (r0 == 0) goto L6f
            X.0yu5 r4 = r0.LIZIZ
        Lf:
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r12.LJJIJIL
            if (r0 == 0) goto L67
            java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial> r0 = r0.b5
            if (r0 == 0) goto L67
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r0, r14)
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r3 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r3
            if (r3 == 0) goto L67
            com.ss.ugc.aweme.pixelplastic.ChangeLiveModeResult r6 = new com.ss.ugc.aweme.pixelplastic.ChangeLiveModeResult
            r5 = 0
            r0 = 1
            r6.<init>(r0, r2)
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = r13.y
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r1 = com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode.STATIC
            if (r0 == r1) goto L47
            com.ss.android.ugc.aweme.album.check.MediaCheckHelper r0 = r12.LJJJJIZL
            if (r0 == 0) goto L71
            if (r4 == 0) goto L6c
            long r7 = r4.LIZJ
        L34:
            int r6 = r3.getDuration()
            boolean r9 = X.C672880QKt.LIZ(r3)
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r12.LJJIJIL
            if (r0 == 0) goto L6a
            boolean r10 = r0.c5
        L42:
            r11 = 1
            com.ss.ugc.aweme.pixelplastic.ChangeLiveModeResult r6 = com.ss.android.ugc.aweme.album.check.MediaCheckHelper.LIZ(r6, r7, r9, r10, r11)
        L47:
            r4 = 1
            if (r6 == 0) goto L72
            boolean r0 = r6.getSuccess()
            if (r0 != r4) goto L72
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = r13.y
            if (r0 == r1) goto L68
            r0 = 1
        L55:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r3.setLiveMode(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode r0 = r13.y
            if (r0 == r1) goto L61
            r5 = 1
        L61:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r13.d = r0
        L67:
            return
        L68:
            r0 = 0
            goto L55
        L6a:
            r10 = 0
            goto L42
        L6c:
            r7 = 0
            goto L34
        L6f:
            r4 = r2
            goto Lf
        L71:
            r6 = r2
        L72:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.setLiveMode(r0)
            r13.d = r0
            com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedView r0 = r12.LJI
            if (r0 != 0) goto L94
            java.lang.String r0 = "videoImageMixedView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L82:
            android.content.Context r1 = r2.getContext()
            if (r6 == 0) goto L8e
            java.lang.String r0 = r6.getToastMsg()
            if (r0 != 0) goto L90
        L8e:
            java.lang.String r0 = "无法开启实况"
        L90:
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
            return
        L94:
            r2 = r0
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController.LJJII(com.ss.android.ugc.aweme.album.model.MyMediaModel, int, X.0yu6):void");
    }

    public final void LJJJJLI(int i, int i2, boolean z) {
        boolean z2;
        String str;
        boolean z3 = true;
        if (i >= 0 && i < this.LJIIJJI.size()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 < 0 || i2 >= this.LJIIJJI.size()) {
            z3 = false;
        }
        if (z2 && z3) {
            MyMediaModel myMediaModelRemove = this.LJIIJJI.remove(i);
            Intrinsics.checkNotNullExpressionValue(myMediaModelRemove, "removeAt(...)");
            MyMediaModel myMediaModel = myMediaModelRemove;
            this.LJIIJJI.add(i2, myMediaModel);
            LJJJJJ();
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment = this.LJIL;
            if (aVMediaChooseBaseFragment != null) {
                aVMediaChooseBaseFragment.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment2 = this.LJJI;
            if (aVMediaChooseBaseFragment2 != null) {
                aVMediaChooseBaseFragment2.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment3 = this.LJJIFFI;
            if (aVMediaChooseBaseFragment3 != null) {
                aVMediaChooseBaseFragment3.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment4 = this.LJJII;
            if (aVMediaChooseBaseFragment4 != null) {
                aVMediaChooseBaseFragment4.IV();
            }
            AVMediaChooseBaseFragment aVMediaChooseBaseFragment5 = this.LJJ;
            if (aVMediaChooseBaseFragment5 != null) {
                aVMediaChooseBaseFragment5.IV();
            }
            C0QRP c0qrpInvoke = this.LJJIII.invoke();
            if (c0qrpInvoke != null) {
                c0qrpInvoke.NA0();
            }
            C0QO0 c0qo0 = this.LJIJ;
            if (c0qo0 != null) {
                c0qo0.LIZ(i, i2);
            }
            AvAlbumModel avAlbumModel = this.LJJIJIL;
            if (avAlbumModel != null && (str = avAlbumModel.i) != null) {
                if (EnableTarotV2.LIZ()) {
                    TarotV2 tarotV2LIZLLL = C0QZ8.LIZLLL(str);
                    if (tarotV2LIZLLL != null) {
                        ((C1880650yvk) tarotV2LIZLLL.LJIIIIZZ.getValue()).LJFF(i, i2);
                    }
                } else {
                    Tarot tarotLIZLLL = C676230QXq.LIZLLL(str);
                    if (tarotLIZLLL != null) {
                        ((C1880650yvk) tarotLIZLLL.LJII.getValue()).LJFF(i, i2);
                    }
                }
            }
            CreativeMonitorExperiment.LJII("edit_clips_order", new ALambdaS26S0010000_16(myMediaModel.isVideoType(), 9));
            ChooseMediaViewModel chooseMediaViewModel = this.LJJIJIIJIL;
            if (chooseMediaViewModel != null) {
                chooseMediaViewModel.vl1(Integer.valueOf(i), Integer.valueOf(i2));
            }
        }
        if (z) {
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LJIIJ;
            if (videoImageMixedBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedAdapter");
                videoImageMixedBaseAdapter = null;
            }
            videoImageMixedBaseAdapter.LLLLLZIL(i, i2);
        }
    }

    public static void LJJJ(VideoImageMixedController videoImageMixedController, Function0 function0, Function0 function02) {
        int i;
        boolean z;
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(videoImageMixedController, 225);
        boolean zLJJJJL = videoImageMixedController.LJJJJL();
        if (zLJJJJL) {
            String str = null;
            if (videoImageMixedController.LJJIJL()) {
                SmartVideoBtn smartVideoBtn = videoImageMixedController.LJII;
                if (smartVideoBtn == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartVideoAnchorBtn");
                    smartVideoBtn = null;
                }
                if (((Boolean) function0.invoke()).booleanValue() && ((Boolean) aLambdaS847S0100000_16.invoke()).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                smartVideoBtn.setSmartVideoBtnEnable(z);
            }
            VideoImageMixedView videoImageMixedView = videoImageMixedController.LJI;
            if (videoImageMixedView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView = null;
            }
            videoImageMixedView.setSmartVideoBtnEnable(((Boolean) aLambdaS847S0100000_16.invoke()).booleanValue());
            VideoImageMixedView videoImageMixedView2 = videoImageMixedController.LJI;
            if (videoImageMixedView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoImageMixedView");
                videoImageMixedView2 = null;
            }
            boolean zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
            boolean zLJJIJIL = videoImageMixedController.LJJIJIL();
            boolean z2 = !((Boolean) function02.invoke()).booleanValue();
            if (zLJJIJIL) {
                DmtTextView dmtTextView = videoImageMixedView2.g;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
                    dmtTextView = null;
                }
                dmtTextView.setTextColor(ContextCompat.getColorStateList(videoImageMixedView2.getContext(), R.color.__res_0x7f06055c));
                DmtTextView dmtTextView2 = videoImageMixedView2.g;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
                    dmtTextView2 = null;
                }
                dmtTextView2.setBackgroundResource(R.drawable.__res_0x7f080c61);
            } else {
                DmtTextView dmtTextView3 = videoImageMixedView2.g;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
                    dmtTextView3 = null;
                }
                dmtTextView3.setTextColor(ContextCompat.getColorStateList(videoImageMixedView2.getContext(), R.color.__res_0x7f06055e));
            }
            if (z2) {
                DmtTextView dmtTextView4 = videoImageMixedView2.g;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
                    dmtTextView4 = null;
                }
                C298490BgC.LIZJ(dmtTextView4, zBooleanValue, true);
            } else {
                DmtTextView dmtTextView5 = videoImageMixedView2.g;
                if (dmtTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
                    dmtTextView5 = null;
                }
                if (zBooleanValue) {
                    i = 0;
                } else {
                    i = 8;
                }
                dmtTextView5.setVisibility(i);
            }
            ChooseMediaViewModel chooseMediaViewModel = videoImageMixedController.LJJIJIIJIL;
            if (chooseMediaViewModel != null) {
                chooseMediaViewModel.Dl1(((Boolean) function0.invoke()).booleanValue(), ((Boolean) aLambdaS847S0100000_16.invoke()).booleanValue(), zLJJJJL, ((Boolean) function02.invoke()).booleanValue());
            }
            if (!videoImageMixedController.LJJIL && ((Boolean) function0.invoke()).booleanValue() && videoImageMixedController.LJIJJ == 0) {
                AvAlbumModel avAlbumModel = videoImageMixedController.LJJIJIL;
                if (avAlbumModel != null) {
                    str = avAlbumModel.E;
                }
                CreativeMonitorExperiment.LJII("ai_upload_icon_show", new ALambdaS67S1000000_16(str, 3));
            }
            videoImageMixedController.LJJIL = ((Boolean) function0.invoke()).booleanValue();
            return;
        }
        ChooseMediaViewModel chooseMediaViewModel2 = videoImageMixedController.LJJIJIIJIL;
        if (chooseMediaViewModel2 == null) {
            return;
        }
        chooseMediaViewModel2.Dl1(false, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0092 A[PHI: r12 r13 r15 r16
      0x0092: PHI (r12v7 java.lang.String) = (r12v0 java.lang.String), (r12v8 java.lang.String) binds: [B:22:0x0090, B:52:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r13v8 int) = (r13v1 int), (r13v9 int) binds: [B:22:0x0090, B:52:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r15v8 int) = (r15v1 int), (r15v9 int) binds: [B:22:0x0090, B:52:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r16v8 java.lang.String) = (r16v1 java.lang.String), (r16v9 java.lang.String) binds: [B:22:0x0090, B:52:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096 A[PHI: r12 r13 r15 r16
      0x0096: PHI (r12v6 java.lang.String) = (r12v0 java.lang.String), (r12v7 java.lang.String) binds: [B:22:0x0090, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r13v7 int) = (r13v1 int), (r13v8 int) binds: [B:22:0x0090, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r15v7 int) = (r15v1 int), (r15v8 int) binds: [B:22:0x0090, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r16v7 java.lang.String) = (r16v1 java.lang.String), (r16v8 java.lang.String) binds: [B:22:0x0090, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099 A[PHI: r11 r12 r13 r15 r16
      0x0099: PHI (r11v0 java.lang.String) = (r11v5 java.lang.String), (r11v6 java.lang.String) binds: [B:26:0x0097, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r12v1 java.lang.String) = (r12v6 java.lang.String), (r12v7 java.lang.String) binds: [B:26:0x0097, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r13v2 int) = (r13v7 int), (r13v8 int) binds: [B:26:0x0097, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r15v2 int) = (r15v7 int), (r15v8 int) binds: [B:26:0x0097, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r16v2 java.lang.String) = (r16v7 java.lang.String), (r16v8 java.lang.String) binds: [B:26:0x0097, B:24:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d A[PHI: r11 r12 r13 r15 r16
      0x009d: PHI (r11v4 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:28:0x009b, B:26:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r12v5 java.lang.String) = (r12v1 java.lang.String), (r12v6 java.lang.String) binds: [B:28:0x009b, B:26:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r13v6 int) = (r13v2 int), (r13v7 int) binds: [B:28:0x009b, B:26:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r15v6 int) = (r15v2 int), (r15v7 int) binds: [B:28:0x009b, B:26:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r16v6 java.lang.String) = (r16v2 java.lang.String), (r16v7 java.lang.String) binds: [B:28:0x009b, B:26:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0 A[PHI: r10 r11 r12 r13 r15 r16
      0x00a0: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:28:0x009b, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:28:0x009b, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r12v4 java.lang.String) = (r12v1 java.lang.String), (r12v5 java.lang.String) binds: [B:28:0x009b, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r13v5 int) = (r13v2 int), (r13v6 int) binds: [B:28:0x009b, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r15v5 int) = (r15v2 int), (r15v6 int) binds: [B:28:0x009b, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r16v5 java.lang.String) = (r16v2 java.lang.String), (r16v6 java.lang.String) binds: [B:28:0x009b, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4 A[PHI: r10 r11 r12 r13 r15 r16
      0x00a4: PHI (r10v1 java.lang.String) = (r10v3 java.lang.String), (r10v4 java.lang.String) binds: [B:32:0x00a2, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r11v1 java.lang.String) = (r11v3 java.lang.String), (r11v4 java.lang.String) binds: [B:32:0x00a2, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r12v2 java.lang.String) = (r12v4 java.lang.String), (r12v5 java.lang.String) binds: [B:32:0x00a2, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r13v3 int) = (r13v5 int), (r13v6 int) binds: [B:32:0x00a2, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r15v3 int) = (r15v5 int), (r15v6 int) binds: [B:32:0x00a2, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r16v3 java.lang.String) = (r16v5 java.lang.String), (r16v6 java.lang.String) binds: [B:32:0x00a2, B:30:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013c A[PHI: r16
      0x013c: PHI (r16v9 java.lang.String) = (r16v0 java.lang.String), (r16v10 java.lang.String) binds: [B:19:0x008b, B:17:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC672920QKx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.ViewStub r31, kotlin.jvm.functions.Function0<java.lang.Boolean> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, kotlin.jvm.functions.Function2<? super android.view.View, ? super android.content.Intent, kotlin.Unit> r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController.LJIIIIZZ(android.view.ViewStub, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0):void");
    }

    public VideoImageMixedController(Bundle bundle, TextView textView, FrameLayout frameLayout, boolean z, HashMap<String, VEUtils.VEVideoFileInfo> selectMediaVideoFileInfo, boolean z2) {
        Intrinsics.checkNotNullParameter(selectMediaVideoFileInfo, "selectMediaVideoFileInfo");
        this.LIZ = bundle;
        this.LIZIZ = textView;
        this.LIZJ = frameLayout;
        this.LIZLLL = z;
        this.LJ = selectMediaVideoFileInfo;
        this.LJFF = z2;
        this.LJIIJJI = new ArrayList<>();
        this.LJIJJ = -1;
        this.LJJIII = AFLambdaS314S0000000_16.get$arr$(129);
        this.LJJIIJ = 1;
        this.LJJIIJZLJL = -1;
        this.LJJIIZ = -1;
        this.LJJIIZI = -1;
        this.LJJIJ = new ArrayList();
        this.LJJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(130));
    }
}
