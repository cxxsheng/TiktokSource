package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.C0SU7;
import X.C711600Rox;
import X.C712140Rpp;
import X.C713110RrO;
import X.C722920SHf;
import X.C724930SOy;
import X.C729370ScW;
import X.InterfaceC723080SHv;
import X.InterfaceC744940T3x;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.ugc.android.editor.base.view.CircleSeekBar;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.base.viewmodel.FragmentType;
import com.ss.ugc.android.editor.bottom.viewmodel.CutViewModel;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VolumeFragment extends DouyinResourcePanelFragment<CutViewModel> {
    public boolean u;
    public NLEResType w;
    public Map<Integer, View> q = new LinkedHashMap();
    public final boolean r = true;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 55));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9301t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 54));
    public float v = 1.0f;

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String CV() {
        return "volume_panel";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean FV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int getContentViewLayoutId() {
        return R.layout.__res_0x7f0d01f1;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/davinci/bottom/panel/VolumeFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VolumeFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean EV() {
        return this.r;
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
        XV("blank");
        super.OV();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final BaseEditorViewModel RV() {
        return (BaseEditorViewModel) C724930SOy.LIZ(this).get(CutViewModel.class);
    }

    public final NLEEditorContext f40() {
        return (NLEEditorContext) this.f9301t.getValue();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void PV() {
        ((CircleSeekBar) _$_findCachedViewById(R.id._402_res_0x7f0ac8e9)).setCurrPosition(C729370ScW.LIZIZ(HV().getCurrentVolumeIntensity()));
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void onConfirmClick() {
        XV("icon");
        super.onConfirmClick();
        HV().refreshVolume();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void zV() {
        super.zV();
        HV().getHide().setValue(FragmentType.VOLUME);
    }

    public final NLEResType WV() {
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLETrackSlot selectedTrackSlot = HV().getNleEditorContext().getSelectedTrackSlot();
        if (selectedTrackSlot == null || (nLESegmentLJJLIIIJILLIZJL = selectedTrackSlot.LJJLIIIJILLIZJL()) == null) {
            return null;
        }
        NLEResType type = nLESegmentLJJLIIIJILLIZJL.getType();
        if (type == null) {
            NLEResourceNode resource = nLESegmentLJJLIIIJILLIZJL.getResource();
            if (resource == null) {
                return null;
            }
            return resource.LJIIIIZZ();
        }
        return type;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String BV() {
        /*
            r5 = this;
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = r5.WV()
            if (r0 == 0) goto L44
            int[] r1 = X.C713110RrO.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L3d
            r0 = 2
            if (r1 != r0) goto L44
            com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.CHANGE_ORIGIN_VOLUME
            java.lang.String r4 = r0.getNameId()
        L1a:
            com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel r0 = r5.HV()
            com.ss.ugc.android.editor.bottom.viewmodel.CutViewModel r0 = (com.ss.ugc.android.editor.bottom.viewmodel.CutViewModel) r0
            float r3 = r0.getCurrentVolumeIntensity()
            X.0SMR r2 = new X.0SMR
            float r1 = r5.v
            r0 = 100
            float r0 = (float) r0
            float r1 = r1 * r0
            java.lang.String r1 = java.lang.String.valueOf(r1)
            float r3 = r3 * r0
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.<init>(r4, r1, r0)
            java.lang.String r0 = X.C2325508x8.LIZJ(r2)
            return r0
        L3d:
            com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.CHANGE_SOUND_EFFECT_VOLUME
            java.lang.String r4 = r0.getNameId()
            goto L1a
        L44:
            com.ss.ugc.android.editor.core.listener.ActionType r0 = com.ss.ugc.android.editor.core.listener.ActionType.CHANGE_MUSIC_VOLUME
            java.lang.String r4 = r0.getNameId()
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.bottom.panel.VolumeFragment.BV():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void NV() {
        String str;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.s.getValue();
        if (interfaceC744940T3x != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(f40());
            mapLIZ.put("volume_value", String.valueOf((int) (this.v * 100)));
            if (this.u) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapLIZ.put("is_entire", str);
            AdvancedEditMobHelperKt.LJIIIZ(interfaceC744940T3x, mapLIZ);
        }
        ((CircleSeekBar) _$_findCachedViewById(R.id._402_res_0x7f0ac8e9)).setOnSliderChangeListener(null);
        super.NV();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void MV() {
        int i;
        NLETrackType nLETrackTypeLJIILJJIL;
        InterfaceC723080SHv editor = HV().getNleEditorContext().getEditor();
        NLEResType nLEResTypeWV = WV();
        if (nLEResTypeWV == null) {
            i = -1;
        } else {
            i = C713110RrO.LIZ[nLEResTypeWV.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    String string = getString(R.string.__res_0x7f110364);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C0SU7.LIZJ(string);
                } else {
                    editor.LJIILIIL(HV().getCurrentVolumeIntensity(), CollectionsKt__CollectionsKt.listOf((Object[]) new NLEResType[]{NLEResType.AUDIO, NLEResType.ALGORITHM_AUDIO}), CommitLevel.COMMIT);
                }
            } else {
                editor.LJIJI(HV().getCurrentVolumeIntensity(), CommitLevel.COMMIT);
            }
        } else {
            editor.LJIILIIL(HV().getCurrentVolumeIntensity(), CollectionsKt__CollectionsJVMKt.listOf(NLEResType.SOUND), CommitLevel.COMMIT);
        }
        NLETrack selectedTrack = HV().getNleEditorContext().getSelectedTrack();
        if (selectedTrack != null) {
            nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(selectedTrack);
        } else {
            nLETrackTypeLJIILJJIL = null;
        }
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.s.getValue();
        if (interfaceC744940T3x != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(f40());
            mapLIZ.put("apply_type", "volume");
            mapLIZ.put("volume_value", String.valueOf((int) (HV().getCurrentVolumeIntensity() * 100)));
            if (nLETrackTypeLJIILJJIL != null) {
                mapLIZ.put("material_cnt", String.valueOf(C712140Rpp.LIZ(C722920SHf.LJIIJ(f40()), nLETrackTypeLJIILJJIL)));
            }
            AdvancedEditMobHelperKt.LIZLLL(interfaceC744940T3x, mapLIZ);
        }
        this.u = true;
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

    public final void XV(String str) {
        String str2;
        float currentVolumeIntensity = HV().getCurrentVolumeIntensity();
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.s.getValue();
        if (interfaceC744940T3x != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(f40());
            mapLIZ.put("volume_value", String.valueOf((int) (currentVolumeIntensity * 100)));
            if (this.u) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            mapLIZ.put("is_entire", str2);
            mapLIZ.put("save_type", str);
            AdvancedEditMobHelperKt.LJJJJZI(interfaceC744940T3x, mapLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0166  */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.bottom.panel.VolumeFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
