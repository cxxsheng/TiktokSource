package com.ss.android.ugc.gamora.editor.toolbar;

import X.C05LI;
import X.C0RE2;
import X.C0S91;
import X.C0SD0;
import X.C1390140mAb;
import X.C2268221DjV;
import X.C420420GTt;
import X.C680400Qfj;
import X.C701330RWe;
import X.C701690RXo;
import X.C715650RvU;
import X.C720690S8q;
import X.C721870SDe;
import X.C751820TUj;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import Y.AObjectS141S0100000_1;
import Y.AObjectS154S0100000_16;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.gamora.editor.music.EditMusicState;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public final class StoryEditToolbarScene extends EditTitlebarScene {
    public final int E;
    public LottieAnimationView F;

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene
    public final void LLJLLL() {
        View view;
        super.LLJLLL();
        C05LI c05li = this.x;
        if (c05li != null && (view = c05li.LJI) != null && (view instanceof ImageView)) {
            ((ImageView) view).setImageResource(R.drawable.__res_0x7f083276);
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LottieAnimationView lottieAnimationView = this.F;
        if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
            lottieAnimationView.removeAllAnimatorListeners();
            lottieAnimationView.cancelAnimation();
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene
    public final void LLJLLIL() {
        boolean zIsLogin;
        boolean zIsLogin2;
        boolean z;
        List<String> blockList;
        String string;
        List<String> allowList;
        String string2;
        Activity activity;
        Intent intent;
        boolean z2;
        InterfaceC497690JWy accountService;
        VideoPublishEditModel videoPublishEditModelLLJJL;
        EditContextModel editContextModel;
        InterfaceC497690JWy accountService2;
        int i;
        ArrayList arrayList = new ArrayList();
        if (VideoPublishEditModelExt.LJJLIIIJJIZ(LLJJL())) {
            if (LLJJL().isSimpleRedPacketHasPaid()) {
                i = R.string.__res_0x7f1174ef;
            } else {
                i = R.string.__res_0x7f1174f3;
            }
            arrayList.add(new C0S91(42, R.drawable.__res_0x7f08329e, i, false, 24));
        }
        if (LLJJL().isDuetSing()) {
            arrayList.add(new C0S91(33, R.drawable.__res_0x7f0832ba, R.string.__res_0x7f11b400, false, 24));
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService2 = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService2.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        if (zIsLogin && C720690S8q.LIZ() && !C701330RWe.LJJIJLIJ(LLJJL().getEditReportModel().getShootWay()) && (videoPublishEditModelLLJJL = LLJJL()) != null && (editContextModel = videoPublishEditModelLLJJL.getEditContextModel()) != null && editContextModel.getEditPageBottomButtonStyle() == 2) {
            arrayList.add(new C0S91(32, EditToolbarIconProvider.LIZ(32, 2), R.string.__res_0x7f117b18, false, 24));
        }
        if (EditToolbarSupportShareMsg.LIZ() && !VideoPublishEditModelExt.LJJIL(LLJJL())) {
            arrayList.add(new C0S91(50, EditToolbarIconProvider.LIZ(50, 2), R.string.__res_0x7f110e47, false, 24));
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ2 = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ2 != null && (accountService = interfaceC765020TsvLIZ2.getAccountService()) != null) {
            zIsLogin2 = accountService.isLogin();
        } else {
            zIsLogin2 = false;
        }
        new C420420GTt(zIsLogin2);
        if (zIsLogin2 && !LLJJL().isSocialExpressStory()) {
            C701330RWe.LJJIJLIJ(LLJJL().getEditReportModel().getShootWay());
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null && aVMusic.musicStatus == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayList.add(new C0S91(29, EditToolbarIconProvider.LIZ(31, 1), R.string.__res_0x7f112a37, z2, 8));
        }
        VideoPublishEditModel videoPublishEditModelLLJJL2 = LLJJL();
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModelLLJJL2, "<this>");
        if (VideoPublishEditModelExtKt.LJZL(LLJJL())) {
            arrayList.add(new C0S91(27, EditToolbarIconProvider.LIZ(27, 2), R.string.__res_0x7f1129ec, false, 24));
        }
        if (VideoPublishEditModelExtKt.LL(LLJJL(), true)) {
            arrayList.add(new C0S91(24, EditToolbarIconProvider.LIZ(24, 2), R.string.__res_0x7f112a4a, false, 24));
        }
        if (LLJJL().isCutVideoFeature() || ((activity = getActivity()) != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("extra_smart_video_show_cut_video", false))) {
            arrayList.add(new C0S91(20, EditToolbarIconProvider.LIZ(13, 2), R.string.__res_0x7f112133, false, 24));
        }
        if (LLJJL().isImageEditMode()) {
            arrayList.add(new C0S91(41, EditToolbarIconProvider.LIZ(41, 2), R.string.__res_0x7f118799, false, 24));
        }
        if (LLJJL().isImageEditMode()) {
            arrayList.add(new C0S91(45, EditToolbarIconProvider.LIZ(45, 2), R.string.__res_0x7f1107bc, false, 24));
        }
        int i2 = 24;
        arrayList.add(new C0S91(3, EditToolbarIconProvider.LIZ(3, 2), R.string.__res_0x7f11b8d3, false, 24));
        if (VideoPublishEditModelExt.LJJIL(LLJJL()) && !LLJJL().isEnableOptimizedRatioMask()) {
            arrayList.add(new C0S91(48, EditToolbarIconProvider.LIZ(48, 2), R.string.__res_0x7f1129d2, false, 24));
        }
        arrayList.add(new C0S91(4, EditToolbarIconProvider.LIZ(4, 2), R.string.__res_0x7f1185e8, false, 24));
        if (C751820TUj.LIZIZ(LLJJL())) {
            i2 = 24;
            arrayList.add(new C0S91(2, EditToolbarIconProvider.LIZ(2, 2), R.string.__res_0x7f112a5d, false, 24));
        }
        arrayList.add(new C0S91(5, EditToolbarIconProvider.LIZ(5, 2), R.string.__res_0x7f113083, false, i2));
        if (C0RE2.LIZ() && !LLJJL().isImageEditMode() && !LLJJL().isKtvMode()) {
            arrayList.add(new C0S91(23, EditToolbarIconProvider.LIZ(23, 2), R.string.__res_0x7f1129c9, false, i2));
        }
        if (!LLJJL().isDuetSing() && (LLJJL().isReaction() || VideoPublishEditModelExt.LJIIIIZZ(LLJJL()) || (C715650RvU.LIZ() && !LLJJL().isImageEditMode()))) {
            arrayList.add(new C0S91(7, EditToolbarIconProvider.LIZ(7, 2), R.string.__res_0x7f1184d8, false, i2));
        }
        if (C715650RvU.LIZ() && !LLJJL().isImageEditMode() && !LLJJL().isDuet() && !LLJJL().isReaction()) {
            arrayList.add(new C0S91(8, R.drawable.__res_0x7f083280, R.string.__res_0x7f112294, false, i2));
        }
        if (VideoPublishEditModelExt.LJIILIIL(LLJJL()) || LLJJL().hasCanvasSupportSubtitleEntrance()) {
            arrayList.add(new C0S91(11, EditToolbarIconProvider.LIZ(11, 2), R.string.__res_0x7f11073e, false, i2));
        }
        VideoPublishEditModel model = LLJJL();
        Intrinsics.checkNotNullParameter(model, "model");
        String str = C1390140mAb.LIZ;
        if (C0SD0.LIZJ() && !model.isTextMode) {
            z = true;
        } else {
            z = false;
        }
        model.isSupportHDR = z;
        if (z) {
            arrayList.add(new C0S91(9, EditToolbarIconProvider.LIZ(9, 2), R.string.__res_0x7f110760, false, i2));
        }
        if (!LLJJL().isCutVideoFeature()) {
            VideoPublishEditModel videoPublishEditModelLLJJL3 = LLJJL();
            Intrinsics.checkNotNullParameter(videoPublishEditModelLLJJL3, "<this>");
            if (videoPublishEditModelLLJJL3.isMultiVideoEditFeature() && !LLJJL().isCanvas()) {
                i2 = i2;
                arrayList.add(new C0S91(13, EditToolbarIconProvider.LIZ(13, 2), R.string.__res_0x7f1129f7, false, i2));
            }
        }
        if (VideoPublishEditModelExt.LJIIJ(LLJJL())) {
            arrayList.add(new C0S91(6, EditToolbarIconProvider.LIZ(6, 2), R.string.__res_0x7f110827, false, i2));
        }
        EditUiConfigSessionReference editUiConfigSessionReference = LLJJL().editUiConfig;
        if (editUiConfigSessionReference != null && (allowList = editUiConfigSessionReference.getAllowList()) != null) {
            Map<Integer, OptimizeEditToolbarLocalPosition> map = C721870SDe.LIZJ;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = map.get(Integer.valueOf(((C0S91) it.next()).LIZ));
                if (optimizeEditToolbarLocalPosition == null || (string2 = optimizeEditToolbarLocalPosition.getConfName()) == null) {
                    string2 = Unit.INSTANCE.toString();
                }
                if (!allowList.contains(string2)) {
                    it.remove();
                }
            }
        }
        EditUiConfigSessionReference editUiConfigSessionReference2 = LLJJL().editUiConfig;
        if (editUiConfigSessionReference2 != null && (blockList = editUiConfigSessionReference2.getBlockList()) != null) {
            Map<Integer, OptimizeEditToolbarLocalPosition> map2 = C721870SDe.LIZJ;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition2 = map2.get(Integer.valueOf(((C0S91) it2.next()).LIZ));
                if (optimizeEditToolbarLocalPosition2 == null || (string = optimizeEditToolbarLocalPosition2.getConfName()) == null) {
                    string = Unit.INSTANCE.toString();
                }
                if (blockList.contains(string)) {
                    it2.remove();
                }
            }
        }
        Pair pair = new Pair(arrayList, -1);
        if (VideoPublishEditModelExt.LJJLIIIJJIZ(LLJJL())) {
            int editIconPosition = RedPacketSettings.LIZ().getEditIconPosition();
            List list2 = (List) pair.getFirst();
            int iIntValue = ((Number) pair.getSecond()).intValue();
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                if (((C0S91) next).LIZ == 42) {
                    if (next != null) {
                        list2.remove(next);
                        list2.add(editIconPosition, next);
                        iIntValue++;
                    }
                }
            }
            pair = new Pair(list2, Integer.valueOf(iIntValue));
        }
        if (((Number) pair.getSecond()).intValue() <= 0) {
            LLJJJIL().gl1(arrayList);
            return;
        }
        EditToolbarViewModel editToolbarViewModelLLJJJIL = LLJJJIL();
        final List value = (List) pair.getFirst();
        final int iIntValue2 = ((Number) pair.getSecond()).intValue();
        editToolbarViewModelLLJJJIL.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        editToolbarViewModelLLJJJIL.setStateImmediate(new Function1<EditToolbarState, EditToolbarState>() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel$setTitleBarItemPair$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ EditToolbarState invoke(EditToolbarState editToolbarState) {
                EditToolbarState setStateImmediate = editToolbarState;
                Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
                return setStateImmediate.copy(setStateImmediate.ui, setStateImmediate.backVisible, setStateImmediate.backTipVisible, setStateImmediate.backTipText, setStateImmediate.titleBarItems, new JediPairEvent<>(new Pair(value, Integer.valueOf(iIntValue2))), setStateImmediate.bottomBarItems, setStateImmediate.promptTitleBarViewMap, setStateImmediate.promptMusicView, setStateImmediate.imLivePhotoIcon, setStateImmediate.imLivePhotoText, setStateImmediate.hideMoreEvent, setStateImmediate.chooseMusicText, setStateImmediate.chooseMusicIcon, setStateImmediate.chooseMusicLoading, setStateImmediate.hasChosenMusic, setStateImmediate.chooseMusicHighlightAnim, setStateImmediate.autoEnhanceIcon, setStateImmediate.autoEnhanceDescription, setStateImmediate.autoEnhanceAnnouncement, setStateImmediate.addHashTagIndirect, setStateImmediate.addHashTagSet, setStateImmediate.removeHashTagIndirect, setStateImmediate.disableNextStepFromOut, setStateImmediate.showSmartVideoEntranceAnim, setStateImmediate.isGuideBubbleShowing, setStateImmediate.redPacketText, setStateImmediate.isBottomBarEnable, setStateImmediate.isEnterByToast);
            }
        });
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!VideoPublishEditModelExt.LJJLIIIJ(LLJJL())) {
            LLJJJIL().hX(1, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryEditToolbarScene(ObjectContainer diContainer, TitleBarComponentConfigure titleBarComponentConfigure) {
        super(diContainer, titleBarComponentConfigure);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.E = 3;
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene, com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (VideoPublishEditModelExt.LJJLIIIJ(LLJJL())) {
            add(R.id.od8, new StoryChooseMusicScene(this.a), "StoryChooseMusicScene");
        }
        subscribeEvent(LLJJJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditToolbarScene.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getChooseMusicHighlightAnim();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 117));
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.e = (EditMusicViewModel) C680400Qfj.LIZIZ(this, (ComponentActivity) activity, SceneExtensionsKt.LJ(this)).LIZ(EditMusicViewModel.class);
        LLJJJ().S().observe(this, new AObjectS154S0100000_16(this, 37));
        LLJJJ().Ax().observe(this, new AObjectS141S0100000_1(view, 74));
        subscribeEvent(LLJJJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditToolbarScene.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getShowSmartVideoEntranceAnim();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 143));
        EditMusicViewModel editMusicViewModel = this.e;
        if (editMusicViewModel != null) {
            subscribeMultiEvent(editMusicViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditToolbarScene.onViewCreated.7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((EditMusicState) obj).getSelectMusic();
                }
            }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 118));
        }
        EditMusicViewModel editMusicViewModel2 = this.e;
        if (editMusicViewModel2 != null) {
            subscribeMultiEvent(editMusicViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditToolbarScene.onViewCreated.9
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((EditMusicState) obj).getSelectMusic();
                }
            }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 141));
        }
        EditMusicViewModel editMusicViewModel3 = this.e;
        if (editMusicViewModel3 != null) {
            subscribeEvent(editMusicViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditToolbarScene.onViewCreated.11
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((EditMusicState) obj).getClearSelectedMusicForce();
                }
            }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 142));
        }
    }
}
