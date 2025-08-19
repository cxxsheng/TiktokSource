package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.C0SE4;
import X.C0SHM;
import X.C0SMR;
import X.C0SNK;
import X.C2268221DjV;
import X.C2325508x8;
import X.C509170JrE;
import X.C711600Rox;
import X.C712140Rpp;
import X.C722920SHf;
import X.C724930SOy;
import X.C846110X1a;
import X.InterfaceC726340SUj;
import X.InterfaceC744940T3x;
import Y.AObjectS155S0100000_17;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.SpeedNormalFragment;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.ugc.android.editor.base.view.ChangeSpeedView;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.base.viewmodel.FragmentType;
import com.ss.ugc.android.editor.bottom.viewmodel.CutViewModel;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SpeedNormalFragment extends DouyinResourcePanelFragment<CutViewModel> {
    public boolean r;
    public float s;
    public Map<Integer, View> q = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9300t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 46));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 47));
    public final boolean v = true;

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String CV() {
        return "speed_normal_panel";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean FV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int getContentViewLayoutId() {
        return R.layout.__res_0x7f0d01ec;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/davinci/bottom/panel/SpeedNormalFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SpeedNormalFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean EV() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final void _$_clearFindViewByIdCache() {
        this.q.clear();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void OV() {
        WV("blank");
        super.OV();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void PV() {
        HV().checkAbsSpeedAndTone();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final BaseEditorViewModel RV() {
        return (BaseEditorViewModel) C724930SOy.LIZ(this).get(CutViewModel.class);
    }

    public final NLEEditorContext f40() {
        return (NLEEditorContext) this.f9300t.getValue();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void onConfirmClick() {
        WV("icon");
        NLETrack selectedTrack = f40().getSelectedTrack();
        if (selectedTrack != null) {
            selectedTrack.setExtra("track_extra_is_user_edit_video", "true");
        }
        super.onConfirmClick();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void zV() {
        super.zV();
        HV().getHide().setValue(FragmentType.SPEED);
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String BV() {
        float fFloatValue;
        String nameId = ActionType.CHANGE_SPEED.getNameId();
        String strValueOf = String.valueOf(this.s);
        Float value = HV().getSpeed().getValue();
        if (value != null) {
            fFloatValue = value.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        return C2325508x8.LIZJ(new C0SMR(nameId, strValueOf, String.valueOf(fFloatValue)));
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void MV() {
        NLETrackType nLETrackTypeLJIILJJIL;
        float fFloatValue;
        NLEEditorContext nleEditorContext = HV().getNleEditorContext();
        NLETrack selectedTrack = HV().getNleEditorContext().getSelectedTrack();
        if (selectedTrack != null) {
            nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(selectedTrack);
        } else {
            nLETrackTypeLJIILJJIL = null;
        }
        if (nLETrackTypeLJIILJJIL == NLETrackType.VIDEO) {
            nleEditorContext.getEditor().LJIIZILJ(new C0SHM(Float.valueOf(HV().getNleEditorContext().getEditor().LJJJZ()), Boolean.TRUE, false, null), CommitLevel.COMMIT);
        } else if (nLETrackTypeLJIILJJIL == NLETrackType.AUDIO) {
            nleEditorContext.getEditor().LJJJ(new C0SHM(Float.valueOf(HV().getNleEditorContext().getEditor().LJJJLL()), Boolean.TRUE, false, null), CommitLevel.COMMIT);
        }
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.u.getValue();
        if (interfaceC744940T3x != null && nLETrackTypeLJIILJJIL != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(nleEditorContext);
            mapLIZ.put("apply_type", "speed");
            Float value = HV().getSpeed().getValue();
            if (value != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            mapLIZ.put("speed_value", C0SE4.LIZ(fFloatValue));
            mapLIZ.put("material_cnt", String.valueOf(C712140Rpp.LIZ(C722920SHf.LJIIJ(nleEditorContext), nLETrackTypeLJIILJJIL)));
            AdvancedEditMobHelperKt.LIZLLL(interfaceC744940T3x, mapLIZ);
        }
        this.r = true;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void NV() {
        String str;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.u.getValue();
        if (interfaceC744940T3x != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(f40());
            mapLIZ.put("speed_value", C0SE4.LIZ(this.s));
            if (this.r) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapLIZ.put("is_entire", str);
            AdvancedEditMobHelperKt.LJII(interfaceC744940T3x, mapLIZ);
        }
        ((ChangeSpeedView) _$_findCachedViewById(R.id.dbx)).setOnSliderChangeListener(null);
        NLETrackSlot selectedTrackSlot = HV().getNleEditorContext().getSelectedTrackSlot();
        super.NV();
        if (selectedTrackSlot != null) {
            NLEModel nLEModelLJIIJ = C722920SHf.LJIIJ(HV().getNleEditorContext());
            String name = selectedTrackSlot.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Intrinsics.checkNotNullParameter(nLEModelLJIIJ, "<this>");
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIJ.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it2.hasNext()) {
                    NLETrackSlot next = it2.next();
                    if (TextUtils.equals(next.getName(), name)) {
                        C722920SHf.LJIJI(HV().getNleEditorContext(), "select_slot_event", new C0SNK(next, 0, null, 14));
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public final View _$_findCachedViewById(int i) {
        if (this.q == null) {
            this.q = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.q.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.q.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void WV(String str) {
        String str2;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.u.getValue();
        if (interfaceC744940T3x != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(f40());
            Float value = HV().getSpeed().getValue();
            if (value != null) {
                mapLIZ.put("speed_value", C0SE4.LIZ(value.floatValue()));
                if (this.r) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                mapLIZ.put("is_entire", str2);
                mapLIZ.put("save_type", str);
            }
            AdvancedEditMobHelperKt.LJJJJLL(interfaceC744940T3x, mapLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        HV().getShow().setValue(FragmentType.SPEED);
        SV("变速");
        KV(_$_findCachedViewById(R.id.dbx));
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            ChangeSpeedView changeSpeedView = (ChangeSpeedView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dbx);
            float fFontScale = changeSpeedView.g * C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
            changeSpeedView.g = fFontScale;
            changeSpeedView.d.setTextSize(fFontScale);
            changeSpeedView.f.setTextSize(changeSpeedView.g);
        }
        C846110X1a c846110X1a = new C846110X1a(0.1f, 100.0f, new ALambdaS848S0100000_17(this, 48));
        c846110X1a.e = new ALambdaS848S0100000_17(this, 49);
        c846110X1a.d = new ALambdaS954S0100000_17(this, 2);
        ViewCompat.setAccessibilityDelegate(_$_findCachedViewById(R.id.dbx), c846110X1a);
        ((ChangeSpeedView) _$_findCachedViewById(R.id.dbx)).setOnSliderChangeListener(new InterfaceC726340SUj() { // from class: X.0SMZ
            @Override // X.InterfaceC726340SUj
            public final void LIZJ() {
            }

            @Override // X.InterfaceC726340SUj
            public final void LJIJ() {
            }

            @Override // X.InterfaceC726340SUj
            public final void onChange() {
            }

            @Override // X.InterfaceC726340SUj
            public final void LIZ(int i) {
                this.LIZ.JV();
                int i2 = i / 10;
                this.LIZ.HV().changeSpeed(Float.valueOf((i2 * 10) / 100.0f), Boolean.TRUE, false);
                this.LIZ.HV().getNleEditorContext().getPlayer().LJIILIIL();
                InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.LIZ.u.getValue();
                if (interfaceC744940T3x != null) {
                    Map<String, String> mapLIZ = C711600Rox.LIZ(this.LIZ.f40());
                    mapLIZ.put("speed_value", String.valueOf(i2 / 10.0f));
                    AdvancedEditMobHelperKt.LJIIL(interfaceC744940T3x, mapLIZ);
                }
            }

            @Override // X.InterfaceC726340SUj
            public final void LIZIZ(float f, int i, int i2) {
                TextView textView;
                View contentView;
                View contentView2;
                PopupWindow popupWindow = this.LIZ.k;
                TextView textView2 = null;
                if (popupWindow != null && (contentView2 = popupWindow.getContentView()) != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.tv_content);
                } else {
                    textView = null;
                }
                PopupWindow popupWindow2 = this.LIZ.k;
                if (popupWindow2 != null && (contentView = popupWindow2.getContentView()) != null) {
                    textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._3hy_res_0x7f0abf96);
                }
                if (textView != null) {
                    String str = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf((i2 / 10) / 10.0f)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
                if (textView2 != null) {
                    textView2.setText("x");
                }
                if (i == 0) {
                    SpeedNormalFragment speedNormalFragment = this.LIZ;
                    speedNormalFragment.TV(f, ((ChangeSpeedView) this.LIZ._$_findCachedViewById(R.id.dbx)).getHandleCenterRelativeY() + ((ChangeSpeedView) this.LIZ._$_findCachedViewById(R.id.dbx)).getHandleRadius(), speedNormalFragment._$_findCachedViewById(R.id.dbx));
                } else {
                    SpeedNormalFragment speedNormalFragment2 = this.LIZ;
                    speedNormalFragment2.UV(f, speedNormalFragment2._$_findCachedViewById(R.id.dbx));
                }
            }
        });
        HV().getSpeed().observe(getViewLifecycleOwner(), new AObjectS155S0100000_17(this, 3));
        HV().getSpeedUpdate().observe(getViewLifecycleOwner(), new C509170JrE(new ALambdaS901S0100000_17(this, 41)));
        HV().getTrackSelectChangedEvent().observe(getViewLifecycleOwner(), new C509170JrE(new ALambdaS901S0100000_17(this, 42)));
        HV().getDisableApplyAll().observe(getViewLifecycleOwner(), new C509170JrE(new ALambdaS901S0100000_17(this, 43)));
        HV().getSlotSelectChangedEvent().observe(getViewLifecycleOwner(), new C509170JrE(new ALambdaS901S0100000_17(this, 44)));
        HV().checkAbsSpeedAndTone();
        Float value = HV().getSpeed().getValue();
        if (value != null) {
            fFloatValue = value.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        this.s = fFloatValue;
    }
}
