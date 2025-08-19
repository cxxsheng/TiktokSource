package com.ss.android.ugc.aweme.comment.keyboard.refactor.image;

import X.C1036370cy0;
import X.C1036380cy1;
import X.C1048040dGp;
import X.C1049280dIp;
import X.C1049780dJd;
import X.C1052020dNF;
import X.C1052230dNa;
import X.C1054440dR9;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1058500dXh;
import X.C840780Wrp;
import X.InterfaceC1036390cy2;
import X.InterfaceC1038780d1t;
import X.InterfaceC1049000dIN;
import X.InterfaceC1049550dJG;
import X.InterfaceC1056560dUZ;
import X.InterfaceC1058160dX9;
import X.InterfaceC1058480dXf;
import X.InterfaceC840750Wrm;
import Y.ACListenerS61S0100000_24;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageModule;
import com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.ImageSource;
import com.ss.android.ugc.aweme.comment.model.VideoModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImageModule extends BaseCmtInputModule<C1048040dGp, C1049280dIp> implements InterfaceC840750Wrm {

    /* renamed from: m, reason: collision with root package name */
    public View f8989m;
    public boolean n;
    public boolean o;

    @Override // X.InterfaceC840750Wrm
    public final boolean ZJ() {
        InputFunctionConfig inputFunctionConfig = this.e.A;
        if (inputFunctionConfig == null || !inputFunctionConfig.isImageDisabled()) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIL() {
        String strLJIIJ;
        CommentRoot<?> commentRoot = this.e.d;
        CharSequence charSequenceER = null;
        if (commentRoot != null) {
            strLJIIJ = C1052020dNF.LJIIJ(commentRoot);
        } else {
            strLJIIJ = null;
        }
        C1058500dXh c1058500dXh = InterfaceC1058480dXf.g0;
        C1055690dTA c1055690dTA = this.e;
        c1058500dXh.getClass();
        InterfaceC1058480dXf interfaceC1058480dXfLIZ = C1058500dXh.LIZ(c1055690dTA);
        if (interfaceC1058480dXfLIZ != null) {
            charSequenceER = interfaceC1058480dXfLIZ.eR();
        }
        return Intrinsics.areEqual(strLJIIJ, charSequenceER);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            r10 = this;
            X.0dTA r0 = r10.e
            androidx.fragment.app.FragmentActivity r0 = r0.b
            X.C1064160dgp.LIZIZ(r0)
            X.0dTA r0 = r10.e
            boolean r1 = com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils.LIZ(r0)
            r2 = 0
            r0 = 1
            if (r1 == 0) goto L5c
            X.0dcG r3 = new X.0dcG
            X.0dTA r4 = r10.e
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r5 = r4.A
            com.ss.android.ugc.aweme.comment.model.Comment r1 = r4.LJIIIIZZ()
            if (r1 == 0) goto L51
            com.ss.android.ugc.aweme.profile.model.User r1 = r1.getUser()
            if (r1 == 0) goto L51
            r2 = r1
        L24:
            java.lang.String r6 = X.C1042140d7J.LIZLLL(r2)
            X.0dSO r7 = new X.0dSO
            r7.<init>()
            X.0dTA r1 = r10.e
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r8 = r1.g
            boolean r1 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge.LIZ()
            if (r1 == 0) goto L4f
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager.LIZ
            X.0dTA r1 = r10.e
            com.ss.android.ugc.aweme.comment.model.Comment r1 = r1.LJIIIIZZ()
            boolean r1 = com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager.LJ(r1)
            if (r1 == 0) goto L4f
            r9 = 0
        L46:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils.LJII(r3)
        L4c:
            r10.o = r0
            return
        L4f:
            r9 = 1
            goto L46
        L51:
            X.0dTA r1 = r10.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r1.d
            if (r1 == 0) goto L24
            com.ss.android.ugc.aweme.profile.model.User r2 = r1.LIZIZ()
            goto L24
        L5c:
            X.0dTA r1 = r10.e
            com.ss.android.ugc.aweme.comment.model.Comment r1 = r1.LJIIIIZZ()
            if (r1 == 0) goto L9a
            com.ss.android.ugc.aweme.profile.model.User r1 = r1.getUser()
            if (r1 == 0) goto L9a
            r2 = r1
        L6b:
            java.lang.String r5 = X.C1042140d7J.LIZLLL(r2)
            X.0dcG r2 = new X.0dcG
            X.0dTA r3 = r10.e
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r4 = r3.A
            X.0dSW r6 = new X.0dSW
            r6.<init>()
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r7 = r3.g
            boolean r1 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge.LIZ()
            if (r1 == 0) goto L98
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager.LIZ
            X.0dTA r1 = r10.e
            com.ss.android.ugc.aweme.comment.model.Comment r1 = r1.LJIIIIZZ()
            boolean r1 = com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager.LJ(r1)
            if (r1 == 0) goto L98
            r8 = 0
        L91:
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils.LJIIIIZZ(r2)
            goto L4c
        L98:
            r8 = 1
            goto L91
        L9a:
            X.0dTA r1 = r10.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r1.d
            if (r1 == 0) goto L6b
            com.ss.android.ugc.aweme.profile.model.User r2 = r1.LIZIZ()
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageModule.LJJIJLIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dIz
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                ImageView imageView;
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z = false;
                View viewT4 = null;
                if (Intrinsics.areEqual(event, C1049760dJb.LIZ)) {
                    ImageModule imageModule = this.LIZ;
                    imageModule.getClass();
                    C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
                    C1055690dTA c1055690dTA = imageModule.e;
                    c1036960cyx.getClass();
                    InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA);
                    if (interfaceC1036970cyyLIZ != null) {
                        interfaceC1036970cyyLIZ.oL();
                    }
                    C1048760dHz c1048760dHz = InterfaceC1049390dJ0.LLZLL;
                    C1055690dTA c1055690dTA2 = imageModule.e;
                    c1048760dHz.getClass();
                    InterfaceC1049390dJ0 interfaceC1049390dJ0LIZ = C1048760dHz.LIZ(c1055690dTA2);
                    if (interfaceC1049390dJ0LIZ != null) {
                        viewT4 = interfaceC1049390dJ0LIZ.T4();
                    }
                    imageModule.f8989m = viewT4;
                    if (viewT4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewT4, new ACListenerS61S0100000_24(imageModule, 55));
                    }
                    View view = imageModule.f8989m;
                    if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
                        Drawable drawableMutate = imageView.getDrawable().mutate();
                        C1055690dTA c1055690dTA3 = imageModule.e;
                        DrawableCompat.setTint(drawableMutate, CommentColorUtil.LIZ(c1055690dTA3.b, R.color.TextSecondary, c1055690dTA3.g));
                    }
                    View view2 = imageModule.f8989m;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    C1055690dTA c1055690dTA4 = imageModule.e;
                    int i = c1055690dTA4.p;
                    if (i != 1 && i != 2 && i != 3) {
                        C1054440dR9.LIZLLL(c1055690dTA4.d, c1055690dTA4.q);
                        return;
                    }
                    return;
                }
                if (event instanceof C1049730dJY) {
                    ImageModule imageModule2 = this.LIZ;
                    Bundle bundle = ((C1049730dJY) event).LIZ;
                    if (bundle != null) {
                        imageModule2.getClass();
                        if (bundle.getBoolean("clickImage")) {
                            z = true;
                        }
                    }
                    imageModule2.n = z;
                    return;
                }
                if (!(event instanceof C1057430dVy) || !this.LIZ.o) {
                    return;
                }
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().unRegisterFlowControlCallback("CommentImagePresenter.callback");
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    public final void LJJIJIIJIL(MediaModel mediaModel) {
        VideoModel videoModelLJI = ImagesOpenAlbumUtils.LJI(this.e.LJI(), mediaModel);
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            inputContentLJI.LIZIZ = "comment_image_icon";
        }
        InterfaceC1049000dIN interfaceC1049000dINLJJIIZI = LJJIIZI();
        if (interfaceC1049000dINLJJIIZI != null) {
            interfaceC1049000dINLJJIIZI.Sx0();
        }
        InterfaceC1058160dX9 interfaceC1058160dX9LJJIIJZLJL = LJJIIJZLJL();
        if (interfaceC1058160dX9LJJIIJZLJL != null) {
            interfaceC1058160dX9LJJIIJZLJL.Lj1(videoModelLJI);
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
        LJJIJL(1, UGCMonitor.TYPE_VIDEO, null);
    }

    @Override // X.InterfaceC840750Wrm
    public final void lL0(boolean z) {
        String str;
        if (this.n) {
            this.n = false;
            m91(z, false);
            CommentMobParameters commentMobParameters = this.e.s;
            if (commentMobParameters != null && commentMobParameters.getIgnoreMobCmtPicButtonClick()) {
                return;
            }
            C1055690dTA c1055690dTA = this.e;
            Map<String, String> extraMobParams = null;
            if (LJJIJIL()) {
                str = "text";
            } else {
                str = null;
            }
            CommentMobParameters commentMobParameters2 = this.e.s;
            if (commentMobParameters2 != null) {
                extraMobParams = commentMobParameters2.getExtraMobParams();
            }
            C1054440dR9.LIZJ(c1055690dTA, str, extraMobParams, "from_bottom_keyboard");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageModule(C1055690dTA inputContext, C1049280dIp viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC840750Wrm.class, this, fragment);
        }
    }

    @Override // X.InterfaceC840750Wrm
    public final void m91(boolean z, boolean z2) {
        CommentMobParameters commentMobParameters;
        InputContent inputContentLJI;
        String picChallengeEnterMethod;
        if (NoDoubleClickUtils.isDoubleClick(this.f8989m)) {
            return;
        }
        boolean z3 = false;
        if (this.e.b == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Image icon click, showKeyboard=");
        sb.append(z);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        C1055690dTA c1055690dTA = this.e;
        if (c1055690dTA.h || z) {
            c1055690dTA.LJIIL(true);
        }
        CommentMobParameters commentMobParameters2 = this.e.s;
        String str = null;
        if ((commentMobParameters2 == null || (picChallengeEnterMethod = commentMobParameters2.getPicChallengeEnterMethod()) == null || picChallengeEnterMethod.length() == 0) && (commentMobParameters = this.e.s) != null) {
            if (LJJIJIL()) {
                str = "text";
            }
            commentMobParameters.setPicChallengeEnterMethod(str);
        }
        if (z2 && (inputContentLJI = this.e.LJI()) != null && inputContentLJI.LJFF != null) {
            LJJIJLIJ();
            return;
        }
        InputContent inputContentLJI2 = this.e.LJI();
        if (inputContentLJI2 != null && inputContentLJI2.LIZIZ()) {
            C1055690dTA c1055690dTA2 = this.e;
            if (!c1055690dTA2.k && !c1055690dTA2.i) {
                z3 = true;
            }
            CommentInputManagerExtKt.LJI(c1055690dTA2, z3, true, "click_album", null, new ALambdaS855S0100000_24(this, 321));
            return;
        }
        LJJIJLIJ();
    }

    public final void LJJIJ(MediaModel model, ImageSource picture, CommentAlbumFlowResult commentAlbumFlowResult) {
        InterfaceC1058160dX9 interfaceC1058160dX9LJJIIJZLJL;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(picture, "picture");
        ImagesOpenAlbumUtils imagesOpenAlbumUtils = ImagesOpenAlbumUtils.LIZ;
        C1055690dTA c1055690dTA = this.e;
        ImageModel imageModelLJ = imagesOpenAlbumUtils.LJ(c1055690dTA, c1055690dTA.LJI(), model, picture, commentAlbumFlowResult);
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            inputContentLJI.LIZIZ = "comment_image_icon";
        }
        InterfaceC1049000dIN interfaceC1049000dINLJJIIZI = LJJIIZI();
        if (interfaceC1049000dINLJJIIZI != null) {
            interfaceC1049000dINLJJIIZI.Sx0();
        }
        InterfaceC1058160dX9 interfaceC1058160dX9LJJIIJZLJL2 = LJJIIJZLJL();
        if (interfaceC1058160dX9LJJIIJZLJL2 != null) {
            interfaceC1058160dX9LJJIIJZLJL2.A51(imageModelLJ);
        }
        if (CommentFeatureSettingsForPreviewEdit.LIZ() && (interfaceC1058160dX9LJJIIJZLJL = LJJIIJZLJL()) != null) {
            interfaceC1058160dX9LJJIIJZLJL.jv();
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA2 = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA2);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
        LJJIJL(1, UGCMonitor.TYPE_PHOTO, commentAlbumFlowResult);
    }

    public final void LJJIJIIJI(List<? extends MediaModel> mediaModelList, ImageSource imageSource, CommentAlbumFlowResult commentAlbumFlowResult) {
        InterfaceC1038780d1t interfaceC1038780d1t;
        Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        C1055690dTA c1055690dTA = this.e;
        List<ImageModel> listLJFF = ImagesOpenAlbumUtils.LJFF(c1055690dTA, c1055690dTA.LJI(), mediaModelList, imageSource, commentAlbumFlowResult, new ALambdaS961S0100000_24(this, 19));
        InputContent inputContentLJI = this.e.LJI();
        if (inputContentLJI != null) {
            inputContentLJI.LIZIZ = "comment_image_icon";
        }
        if (listLJFF != null) {
            Fragment fragment = this.e.e;
            if (fragment != null && (interfaceC1038780d1t = (InterfaceC1038780d1t) C840780Wrp.LIZ(InterfaceC1038780d1t.class, fragment)) != null) {
                interfaceC1038780d1t.dk(listLJFF);
            }
            LJJIJL(listLJFF.size(), UGCMonitor.TYPE_PHOTO, null);
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA2 = this.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA2);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(int r16, java.lang.String r17, com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult r18) {
        /*
            r15 = this;
            r2 = 0
            r1 = 0
        L2:
            r0 = r16
            if (r1 >= r0) goto L57
            X.0dRB r3 = new X.0dRB
            X.0dTA r0 = r15.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            r11 = 0
            if (r0 == 0) goto L54
            java.lang.String r4 = r0.LIZ
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LIZIZ()
            if (r0 == 0) goto L55
            java.lang.String r5 = r0.getUid()
        L1b:
            X.0dTA r0 = r15.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LIZIZ()
            if (r0 == 0) goto L52
            X.0dTA r0 = r15.e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
            java.lang.String r6 = X.C1044620dBJ.LJIILJJIL(r0)
        L2f:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            r9 = 0
            if (r18 == 0) goto L50
            java.lang.String r11 = r18.getFunctions()
            java.lang.String r12 = r18.getShootPicCmt()
        L3e:
            boolean r13 = X.C1055480dSp.LIZ(r18)
            r14 = 96
            r7 = r17
            r10 = r9
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            X.C1054440dR9.LJ(r3)
            int r1 = r1 + 1
            goto L2
        L50:
            r12 = r11
            goto L3e
        L52:
            r6 = r11
            goto L2f
        L54:
            r4 = r11
        L55:
            r5 = r11
            goto L1b
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.image.ImageModule.LJJIJL(int, java.lang.String, com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult):void");
    }

    @Override // X.InterfaceC840750Wrm
    public final void onActivityResult(int i, int i2, Intent intent) {
        ArrayList parcelableArrayListExtra;
        MediaModel mediaModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult: reqCode=");
        sb.append(i);
        sb.append(", resCode=");
        sb.append(i2);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        if (i != 10001) {
            return;
        }
        if (this.e.LJII()) {
            this.e.LJIIL(false);
            C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
            C1055690dTA c1055690dTA = this.e;
            c1036370cy0.getClass();
            InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA);
            if (interfaceC1049550dJGLIZ != null) {
                interfaceC1049550dJGLIZ.openKeyboard(true, 500L, true);
            }
        }
        if (intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data")) != null && (mediaModel = (MediaModel) CollectionsKt___CollectionsKt.getOrNull(parcelableArrayListExtra, 0)) != null) {
            if (C1049780dJd.LIZ() && mediaModel.isVideoType()) {
                LJJIJIIJIL(mediaModel);
            } else {
                LJJIJ(mediaModel, ImageSource.PICTURE, null);
            }
        }
    }
}
