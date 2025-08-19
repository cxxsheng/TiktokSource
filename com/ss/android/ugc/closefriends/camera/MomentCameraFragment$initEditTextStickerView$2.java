package com.ss.android.ugc.closefriends.camera;

import X.C1371380lgL;
import X.C1372560liF;
import X.C1770930w4m;
import X.C1771040w4x;
import X.C1771120w55;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C730390SeA;
import X.C730400SeB;
import X.C940680aTf;
import X.C942780aX3;
import X.InterfaceC1372570liG;
import X.InterfaceC940690aTg;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import java.util.List;
import java.util.Locale;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS116S1200000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes30.dex */
public final class MomentCameraFragment$initEditTextStickerView$2 implements InterfaceC1372570liG {
    public final /* synthetic */ MomentCameraFragment LIZ;

    @Override // X.InterfaceC1372570liG
    public final void LIZLLL(int i) {
    }

    @Override // X.InterfaceC1372570liG
    public final void onShow(int i) {
    }

    @Override // X.InterfaceC1372570liG
    public final void LJII() {
        C1372560liF c1372560liF = this.LIZ.n;
        if (c1372560liF != null) {
            c1372560liF.a.LIZ();
        }
    }

    public MomentCameraFragment$initEditTextStickerView$2(MomentCameraFragment momentCameraFragment) {
        this.LIZ = momentCameraFragment;
    }

    @Override // X.InterfaceC1372570liG
    public final void LJFF(C1371380lgL type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC1372570liG
    public final void LIZ(Function1<? super String, Unit> doneFunc) {
        Intrinsics.checkNotNullParameter(doneFunc, "doneFunc");
        CanvasBgResManager canvasBgResManager = CanvasBgResManager.a;
        if (CanvasBgResManager.LIZ()) {
            LJIIIIZZ(doneFunc);
        } else {
            BuildersKt__Builders_commonKt.launch$default(canvasBgResManager, null, null, new MomentCameraFragment$initEditTextStickerView$2$changeCanvasBg$1(this.LIZ, this, doneFunc, null), 3, null);
        }
    }

    @Override // X.InterfaceC1372570liG
    public final void LIZIZ(boolean z) {
        MomentPublishViewModel momentPublishViewModelVV;
        String str;
        if (z && (momentPublishViewModelVV = this.LIZ.vV()) != null && (str = momentPublishViewModelVV.c) != null) {
            C942780aX3 c942780aX3 = new C942780aX3();
            C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
            c942780aX3.LJ("to_status", "color", c940680aTf);
            c942780aX3.LJ("creation_id", str, c940680aTf);
            c942780aX3.LJ("shoot_way", "close_friends_moment", c940680aTf);
            C1771900w6L.LIZ("change_text_mode", c942780aX3.LIZ);
        }
    }

    @Override // X.InterfaceC1372570liG
    public final void LJI(int i) {
        String str;
        String str2;
        MomentPublishViewModel momentPublishViewModelVV = this.LIZ.vV();
        if (momentPublishViewModelVV != null && (str = momentPublishViewModelVV.c) != null) {
            if (i != 1) {
                if (i != 2 && i == 3) {
                    str2 = "right";
                } else {
                    str2 = "center";
                }
            } else {
                str2 = "left";
            }
            C942780aX3 c942780aX3 = new C942780aX3();
            C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
            c942780aX3.LJ("paragraph_style", str2, c940680aTf);
            c942780aX3.LJ("creation_id", str, c940680aTf);
            c942780aX3.LJ("shoot_way", "close_friends_moment", c940680aTf);
            C1771900w6L.LIZ("select_text_paragraph", c942780aX3.LIZ);
        }
    }

    public final void LJIIIIZZ(Function1<? super String, Unit> function1) {
        List<String> listYk1;
        int size;
        MomentShootInfo momentShootInfo;
        MomentPublishViewModel momentPublishViewModelVV = this.LIZ.vV();
        if (momentPublishViewModelVV != null && (listYk1 = momentPublishViewModelVV.Yk1()) != null && (size = listYk1.size()) != 0) {
            int i = momentPublishViewModelVV.f13779m + 1;
            momentPublishViewModelVV.f13779m = i;
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(listYk1, i % size);
            if (str != null) {
                MomentCameraFragment momentCameraFragment = this.LIZ;
                MomentPublishViewModel momentPublishViewModelVV2 = momentCameraFragment.vV();
                if (momentPublishViewModelVV2 == null || (momentShootInfo = momentPublishViewModelVV2.d) == null) {
                    momentShootInfo = new MomentShootInfo();
                }
                momentCameraFragment.BV(momentShootInfo, str, new ALambdaS116S1200000_35(momentCameraFragment, (MomentCameraFragment) function1, (Function1<? super String, Unit>) str, (String) 0));
            }
        }
    }

    @Override // X.InterfaceC1372570liG
    public final void LIZJ(int i) {
        C942780aX3 c942780aX3 = new C942780aX3();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("shoot_way", "close_friends_moment", c940680aTf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        String hexString = Integer.toHexString(i);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = hexString.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb.append(upperCase);
        c942780aX3.LJ("color", StringBuilderCache.release(sb), c940680aTf);
        C1771900w6L.LIZ("select_text_color", c942780aX3.LIZ);
    }

    @Override // X.InterfaceC1372570liG
    public final void LJ(C730400SeB c730400SeB, boolean z, int i, boolean z2, boolean z3, boolean z4) {
        MomentPageStage momentPageStage;
        Object orNull;
        MomentShootInfo momentShootInfo;
        int iIndexOf;
        List<String> listYk1;
        int size;
        Triple<NLETrack, NLETrackSlot, Integer> tripleLIZ;
        int i2;
        MomentShootInfo momentShootInfo2;
        PublishMediaType sourceType;
        MomentShootInfo momentShootInfo3;
        NLEEditor nLEEditorZk1;
        NLEEditor nLEEditorZk12;
        NLEModel nLEModelLJIIIZ;
        C1770930w4m c1770930w4m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEditTextStickerViewHide, isCancel: ");
        sb.append(z);
        C1771850w6G.LJI("IMCameraFragment", StringBuilderCache.release(sb));
        MomentCameraFragment momentCameraFragment = this.LIZ;
        MomentCameraStageViewModel momentCameraStageViewModel = momentCameraFragment.d;
        String str = null;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.c;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.SHOOT) {
            if (z) {
                if (momentCameraStageViewModel != null) {
                    momentCameraStageViewModel.onStageChange(MomentPageStage.PUBLISH);
                }
                MomentCameraFragment momentCameraFragment2 = this.LIZ;
                momentCameraFragment2.o = 3;
                MomentPublishViewModel momentPublishViewModelVV = momentCameraFragment2.vV();
                if (momentPublishViewModelVV != null && ((c1770930w4m = this.LIZ.e) == null || !c1770930w4m.a)) {
                    momentPublishViewModelVV.delete();
                }
                String picFrame = this.LIZ.wV().bl1().getMobDesc();
                Intrinsics.checkNotNullParameter(picFrame, "picFrame");
                C942780aX3 c942780aX3 = new C942780aX3();
                C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
                c942780aX3.LJ("change_method", "tab_bar_click", c940680aTf);
                c942780aX3.LJ("to_status", "fast_shoot", c940680aTf);
                c942780aX3.LJ("pic_frame", picFrame, c940680aTf);
                C1771900w6L.LIZ("change_camera_mode", c942780aX3.LIZ);
                return;
            }
        } else if (z && c730400SeB != null && c730400SeB.LJIIIZ) {
            MomentPublishViewModel momentPublishViewModelVV2 = momentCameraFragment.vV();
            if (momentPublishViewModelVV2 != null && (listYk1 = momentPublishViewModelVV2.Yk1()) != null && (size = listYk1.size()) != 0) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(listYk1, momentPublishViewModelVV2.f13779m % size);
            } else {
                orNull = null;
            }
            String str2 = c730400SeB.LJIIIIZZ;
            if (str2 != null) {
                MomentCameraFragment momentCameraFragment3 = this.LIZ;
                if ((!StringsKt__StringsKt.isBlank(str2)) && !Intrinsics.areEqual(str2, orNull)) {
                    MomentPublishViewModel momentPublishViewModelVV3 = momentCameraFragment3.vV();
                    if (momentPublishViewModelVV3 != null) {
                        List<String> listYk12 = momentPublishViewModelVV3.Yk1();
                        if (listYk12 != null) {
                            iIndexOf = listYk12.indexOf(str2);
                        } else {
                            iIndexOf = momentPublishViewModelVV3.f13779m;
                        }
                        momentPublishViewModelVV3.f13779m = iIndexOf;
                    }
                    MomentPublishViewModel momentPublishViewModelVV4 = momentCameraFragment3.vV();
                    if (momentPublishViewModelVV4 == null || (momentShootInfo = momentPublishViewModelVV4.d) == null) {
                        momentShootInfo = new MomentShootInfo();
                    }
                    momentCameraFragment3.BV(momentShootInfo, str2, new ALambdaS919S0100000_35(momentCameraFragment3, 161));
                }
            }
        }
        MomentCameraStageViewModel momentCameraStageViewModel2 = this.LIZ.d;
        if (momentCameraStageViewModel2 != null) {
            momentCameraStageViewModel2.onStageChange(MomentPageStage.PUBLISH);
        }
        MomentCameraFragment momentCameraFragment4 = this.LIZ;
        momentCameraFragment4.o = 3;
        MomentPublishViewModel momentPublishViewModelVV5 = momentCameraFragment4.vV();
        if (momentPublishViewModelVV5 != null && (nLEEditorZk12 = momentPublishViewModelVV5.Zk1()) != null && (nLEModelLJIIIZ = nLEEditorZk12.LJIIIZ()) != null) {
            tripleLIZ = C730390SeA.LIZ(nLEModelLJIIIZ, c730400SeB, i);
        } else {
            tripleLIZ = null;
        }
        MomentPublishViewModel momentPublishViewModelVV6 = this.LIZ.vV();
        if (momentPublishViewModelVV6 != null && (nLEEditorZk1 = momentPublishViewModelVV6.Zk1()) != null) {
            nLEEditorZk1.LIZJ();
        }
        PreviewPanelViewModel previewPanelViewModel = (PreviewPanelViewModel) this.LIZ.j.getValue();
        if (previewPanelViewModel != null) {
            previewPanelViewModel.el1(tripleLIZ);
        }
        C1771120w55 c1771120w55UV = this.LIZ.uV();
        if (c1771120w55UV != null) {
            c1771120w55UV.Yk1();
        }
        if (!z) {
            MomentPublishViewModel momentPublishViewModelVV7 = this.LIZ.vV();
            if (momentPublishViewModelVV7 != null && (momentShootInfo3 = momentPublishViewModelVV7.d) != null && momentShootInfo3.getHasBrushEdit()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            MomentPublishViewModel momentPublishViewModelVV8 = this.LIZ.vV();
            if (momentPublishViewModelVV8 != null && (momentShootInfo2 = momentPublishViewModelVV8.d) != null && (sourceType = momentShootInfo2.getSourceType()) != null) {
                int i3 = C1771040w4x.LIZ[sourceType.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2 && i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                str = "text";
                            }
                        } else {
                            str = "Graffiti";
                        }
                    } else {
                        str = UGCMonitor.TYPE_PHOTO;
                    }
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
            }
            C942780aX3 c942780aX32 = new C942780aX3();
            C940680aTf c940680aTf2 = InterfaceC940690aTg.LIZ;
            c942780aX32.LJ("moment_type", str, c940680aTf2);
            c942780aX32.LJ("is_painted", String.valueOf(i2), c940680aTf2);
            c942780aX32.LJ("content_source", "shoot", c940680aTf2);
            c942780aX32.LIZ(0, "is_direct_shoot");
            C1771900w6L.LIZ("enter_moment_post_page", c942780aX32.LIZ);
        }
    }
}
