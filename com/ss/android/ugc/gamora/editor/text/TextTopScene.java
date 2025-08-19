package com.ss.android.ugc.gamora.editor.text;

import X.C0S0W;
import X.C0S0Y;
import X.C0S87;
import X.C0S8H;
import X.C0TDB;
import X.C421870GZi;
import X.C513510JyE;
import X.C701690RXo;
import X.C709130Rky;
import X.C716270RwU;
import X.C716280RwV;
import X.C720480S7v;
import X.C744790T3i;
import X.C744800T3j;
import X.C745370T5o;
import X.InterfaceC709620Rll;
import X.InterfaceC719620S4n;
import X.InterfaceC719990S5y;
import X.InterfaceC720000S5z;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.ss.android.ugc.gamora.editor.toolbar.StoryChooseMusicScene;
import com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.poi.POIModel;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS99S1200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public final class TextTopScene extends EditTitlebarScene {
    public final VideoPublishEditModel E;
    public long F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13884J;
    public final Lazy K;

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene
    public final void LLJLLIL() {
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final InterfaceC720000S5z LLLILZ() {
        return (InterfaceC720000S5z) this.H.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public final void LLLIILIL() {
        C701690RXo.LJ().LJI(C421870GZi.LIZ, C701690RXo.LJ().LIZJ);
        ((InterfaceC719620S4n) this.G.getValue()).Lo0(false);
        Activity activity = getActivity();
        if (activity != null) {
            if (activity.getIntent().getIntExtra("extra_request_code", -1) != -1) {
                activity.setResult(-1);
            }
            activity.finish();
            if (activity.getIntent().getIntExtra("extra_request_code", -1) != -1) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    activity.overridePendingTransition(R.anim.activity_no_anim, R.anim.__res_0x7f01048f);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                return;
            }
            activity.overridePendingTransition(R.anim.activity_no_anim, R.anim.bottom_out);
        }
    }

    public final void LLLIIL(String str) {
        EditOriginTextModel originTextModel = LLJJL().getOriginTextModel();
        if (originTextModel != null) {
            if (str == null) {
                str = "";
            }
            originTextModel.setContent(str);
        }
        ((InterfaceC709620Rll) this.f13884J.getValue()).Ms0();
        VideoEditPageMobHelper.LLIIII(LLJJL(), 0, "save_and_return");
        LLLIILIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTopScene(ObjectContainer diContainer) {
        super(diContainer, null);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(LLJJL());
        Intrinsics.checkNotNullExpressionValue(videoPublishEditModelMakeCopy, "makeCopy(...)");
        this.E = videoPublishEditModelMakeCopy;
        this.G = GamoraAlsExtKt.LIZ(this, InterfaceC719620S4n.class);
        this.H = GamoraAlsExtKt.LIZ(this, InterfaceC720000S5z.class);
        this.I = GamoraAlsExtKt.LIZ(this, InterfaceC719990S5y.class);
        this.f13884J = GamoraAlsExtKt.LIZ(this, InterfaceC709620Rll.class);
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1036));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C709130Rky c709130Rky) {
        int i;
        int i2 = 1;
        boolean z = false;
        if (c709130Rky == null || c709130Rky.LIZIZ != 0) {
            long j = this.F;
            if (j != 0 && (c709130Rky == null || j != c709130Rky.LIZIZ)) {
                return;
            }
        }
        Pair pair = (Pair) LLJJJ().Xf().getValue();
        if (pair != null && ((Boolean) pair.getFirst()).booleanValue()) {
            if (c709130Rky != null) {
                i = c709130Rky.LIZJ;
            } else {
                i = 1;
            }
            LLJJJ().Cp0(i, false);
            EditSaveLocalHelper editSaveLocalHelper = (EditSaveLocalHelper) this.K.getValue();
            if (c709130Rky != null) {
                i2 = c709130Rky.LIZJ;
                z = c709130Rky.LIZLLL;
            }
            editSaveLocalHelper.LIZLLL(i2, z);
        }
    }

    public final void LLLILZJ(VideoPublishEditModel videoPublishEditModel, boolean z) {
        Intent intent = new Intent();
        Intrinsics.checkNotNull(videoPublishEditModel, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra("args", (Serializable) videoPublishEditModel);
        if (z) {
            C0S8H c0s8h = C0S8H.LIZ;
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C720480S7v c720480S7v = new C720480S7v((FragmentActivity) activityRequireActivity, intent, null, this.F);
            c0s8h.getClass();
            C0S8H.LIZ(c720480S7v);
            return;
        }
        C0S8H c0s8h2 = C0S8H.LIZ;
        Activity activityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C0S87 c0s87 = new C0S87((FragmentActivity) activityRequireActivity2, intent, null, this.F);
        c0s8h2.getClass();
        C0S8H.LIZ(c0s87);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.ss.android.ugc.aweme.view.DuxMultiStylePrompt, com.ss.android.ugc.aweme.view.DuxPopoverPrompt] */
    public final void LLLIZZ(String str, C744800T3j c744800T3j) {
        EditTextRootScene editTextRootScene;
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        arrayList.add(new C0S0Y("放弃修改", Integer.valueOf(R.drawable.__res_0x7f082593), true, null, new ALambdaS490S0200000_17(objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) this, (TextTopScene) 426), 8));
        arrayList.add(new C0S0Y("保存修改", Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS99S1200000_17(str, (String) this, (TextTopScene) objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) 6), 12));
        C0S0W c0s0w = new C0S0W(arrayList, null);
        C716280RwV c716280RwVLIZ = C744790T3i.LIZ(c744800T3j);
        if (c716280RwVLIZ == null) {
            return;
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ?? LIZ = C716270RwU.LIZ(activity, c0s0w, c716280RwVLIZ, new ALambdaS848S0100000_17(this, 1038));
        objectRef.element = LIZ;
        LIZ.LJFF(0, 0);
        Scene parentScene = getParentScene();
        if ((parentScene instanceof EditTextRootScene) && (editTextRootScene = (EditTextRootScene) parentScene) != null) {
            editTextRootScene.LLJLLL();
        }
        VideoEditPageMobHelper.LLIIIILZ(0, LLJJL());
    }

    public static boolean LLLILZLLLI(VideoPublishEditModel curModel, VideoPublishEditModel originModel) {
        String poiId;
        String poiId2;
        String bgColor;
        String bgColor2;
        String textColor;
        String textColor2;
        String bgEffectId;
        Intrinsics.checkNotNullParameter(curModel, "curModel");
        Intrinsics.checkNotNullParameter(originModel, "originModel");
        if (Intrinsics.areEqual(originModel.musicId, curModel.musicId) && Intrinsics.areEqual(originModel.getMusicPath(), curModel.getMusicPath()) && originModel.voiceVolume == curModel.voiceVolume && originModel.musicVolume == curModel.musicVolume && originModel.mMusicStart == curModel.mMusicStart && originModel.mMusicEnd == curModel.mMusicEnd) {
            POIModel pOIModel = originModel.getPOIModel();
            String bgEffectId2 = null;
            if (pOIModel != null) {
                poiId = pOIModel.getPoiId();
            } else {
                poiId = null;
            }
            POIModel pOIModel2 = curModel.getPOIModel();
            if (pOIModel2 != null) {
                poiId2 = pOIModel2.getPoiId();
            } else {
                poiId2 = null;
            }
            if (Intrinsics.areEqual(poiId, poiId2) && !C0TDB.LIZ(originModel, null, curModel)) {
                EditPermissionModel editPermissionModel = curModel.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
                C745370T5o c745370T5oLJIILIIL = C0TDB.LJIILIIL(curModel);
                EditPermissionModel editPermissionModel2 = originModel.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
                if (!C0TDB.LIZIZ(editPermissionModel, c745370T5oLJIILIIL, editPermissionModel2)) {
                    EditOriginTextModel originTextModel = originModel.getOriginTextModel();
                    if (originTextModel != null) {
                        bgColor = originTextModel.getBgColor();
                    } else {
                        bgColor = null;
                    }
                    EditOriginTextModel originTextModel2 = curModel.getOriginTextModel();
                    if (originTextModel2 != null) {
                        bgColor2 = originTextModel2.getBgColor();
                    } else {
                        bgColor2 = null;
                    }
                    if (Intrinsics.areEqual(bgColor, bgColor2)) {
                        EditOriginTextModel originTextModel3 = originModel.getOriginTextModel();
                        if (originTextModel3 != null) {
                            textColor = originTextModel3.getTextColor();
                        } else {
                            textColor = null;
                        }
                        EditOriginTextModel originTextModel4 = curModel.getOriginTextModel();
                        if (originTextModel4 != null) {
                            textColor2 = originTextModel4.getTextColor();
                        } else {
                            textColor2 = null;
                        }
                        if (Intrinsics.areEqual(textColor, textColor2)) {
                            EditOriginTextModel originTextModel5 = originModel.getOriginTextModel();
                            if (originTextModel5 != null) {
                                bgEffectId = originTextModel5.getBgEffectId();
                            } else {
                                bgEffectId = null;
                            }
                            EditOriginTextModel originTextModel6 = curModel.getOriginTextModel();
                            if (originTextModel6 != null) {
                                bgEffectId2 = originTextModel6.getBgEffectId();
                            }
                            if (Intrinsics.areEqual(bgEffectId, bgEffectId2)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene, com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        add(R.id.od8, new StoryChooseMusicScene(this.a), "StoryChooseMusicScene");
        LLJJJ().k01().observe(this, new C513510JyE(new ALambdaS901S0100000_17(this, 868)));
        LLJJJ().Xf1().observe(this, new C513510JyE(new ALambdaS901S0100000_17(this, 871)));
        LLJJJ().f2().observe(this, new C513510JyE(new ALambdaS901S0100000_17(this, 872)));
        ((InterfaceC719620S4n) this.G.getValue()).FN0().observe(this, new AObjectS286S0100000_16(this, 590));
        LLJJJIL().p.observe(this, new C513510JyE(new ALambdaS901S0100000_17(this, 873)));
        ImageView imageView = this.h;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (imageView != null) {
            layoutParams = imageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 4.0f);
        }
        ImageView imageView2 = this.h;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
        }
        EventBusWrapper.register(this);
        this.F = System.currentTimeMillis();
    }
}
