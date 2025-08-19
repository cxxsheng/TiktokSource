package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.AbstractC726330SUi;
import X.C0BIX;
import X.C0SMR;
import X.C711600Rox;
import X.C723000SHn;
import X.InterfaceC744940T3x;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.AudioDesalinationFragment;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.ugc.android.editor.base.view.CircleSeekBar;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.base.viewmodel.FragmentType;
import com.ss.ugc.android.editor.bottom.viewmodel.AudioViewModel;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioDesalinationFragment extends DouyinResourcePanelFragment<AudioViewModel> {
    public Map<Integer, View> q = new LinkedHashMap();
    public final boolean r = true;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9297t;

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String CV() {
        return "audio_desalination";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean FV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int GV() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int getContentViewLayoutId() {
        return R.layout.__res_0x7f0d01e6;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/davinci/bottom/panel/AudioDesalinationFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AudioDesalinationFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final boolean EV() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int AV() {
        return (int) DuxUnitExtensionKt.dp2px(5.0f);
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes52.dex */
    public static final class ChangeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ChangeType[] $VALUES;
        public static final ChangeType FADEIN;
        public static final ChangeType FADEOUT;
        public static final ChangeType NONE;

        public static EnumEntries<ChangeType> getEntries() {
            return $ENTRIES;
        }

        public static ChangeType[] values() {
            return (ChangeType[]) $VALUES.clone();
        }

        static {
            ChangeType changeType = new ChangeType("FADEIN", 0);
            FADEIN = changeType;
            ChangeType changeType2 = new ChangeType("FADEOUT", 1);
            FADEOUT = changeType2;
            ChangeType changeType3 = new ChangeType("NONE", 2);
            NONE = changeType3;
            ChangeType[] changeTypeArr = {changeType, changeType2, changeType3};
            $VALUES = changeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(changeTypeArr);
        }

        public static ChangeType valueOf(String str) {
            return (ChangeType) Enum.valueOf(ChangeType.class, str);
        }

        public ChangeType(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final String BV() {
        return GsonUtil.LIZIZ(new C0SMR(ActionType.FADE.getNameId()));
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void OV() {
        XV("blank");
        super.OV();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void onConfirmClick() {
        XV("icon");
        super.onConfirmClick();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final BaseEditorViewModel RV() {
        C723000SHn c723000SHn = AudioViewModel.Companion;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c723000SHn.getClass();
        return C723000SHn.LIZ(fragmentActivityRequireActivity);
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void zV() {
        super.zV();
        HV().getHide().setValue(FragmentType.FADE);
    }

    public AudioDesalinationFragment() {
        ChangeType changeType = ChangeType.FADEIN;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 42));
        this.f9297t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 41));
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void NV() {
        NLETrackSlot selectedTrackSlot;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.s.getValue();
        if (interfaceC744940T3x != null && (selectedTrackSlot = HV().getNleEditorContext().getSelectedTrackSlot()) != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(HV().getNleEditorContext());
            String extra = selectedTrackSlot.getExtra("slot_extra_music_id");
            if (extra == null) {
                extra = "";
            }
            mapLIZ.put("music_id", extra);
            mapLIZ.put("material_duration", String.valueOf(selectedTrackSlot.getDuration() / 1000));
            AdvancedEditMobHelperKt.LJI(interfaceC744940T3x, mapLIZ);
        }
        super.NV();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void PV() {
        float fFloatValue;
        CircleSeekBar circleSeekBar;
        CircleSeekBar circleSeekBar2;
        Float progress = HV().getProgress(true);
        float fFloatValue2 = 0.0f;
        if (progress != null) {
            fFloatValue = progress.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        int i = (int) fFloatValue;
        Float progress2 = HV().getProgress(false);
        if (progress2 != null) {
            fFloatValue2 = progress2.floatValue();
        }
        int i2 = (int) fFloatValue2;
        if (((CircleSeekBar) _$_findCachedViewById(R.id.s8__res_0x7f0a7e68)).getCurrPosition() != i && (circleSeekBar2 = (CircleSeekBar) _$_findCachedViewById(R.id.s8__res_0x7f0a7e68)) != null) {
            circleSeekBar2.setCurrPosition(i);
        }
        if (((CircleSeekBar) _$_findCachedViewById(R.id.s9a)).getCurrPosition() != i2 && (circleSeekBar = (CircleSeekBar) _$_findCachedViewById(R.id.s9a)) != null) {
            circleSeekBar.setCurrPosition(i2);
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

    public final void YV(boolean z) {
        float fFloatValue;
        Float progress = HV().getProgress(true);
        if (progress != null) {
            fFloatValue = progress.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        ((CircleSeekBar) _$_findCachedViewById(R.id.s8__res_0x7f0a7e68)).setCurrPosition((int) (100 * fFloatValue));
        float maxFadeDuration = HV().getMaxFadeDuration() * fFloatValue;
        TextView textView = (TextView) _$_findCachedViewById(R.id._2gu_res_0x7f0ab91b);
        String string = getString(R.string.__res_0x7f11035d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Float.valueOf(maxFadeDuration)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        if (z) {
            String.valueOf(maxFadeDuration);
        }
    }

    public final void ZV(boolean z) {
        float fFloatValue;
        Float progress = HV().getProgress(false);
        if (progress != null) {
            fFloatValue = progress.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        ((CircleSeekBar) _$_findCachedViewById(R.id.s9a)).setCurrPosition((int) (100 * fFloatValue));
        float maxFadeDuration = HV().getMaxFadeDuration() * fFloatValue;
        TextView textView = (TextView) _$_findCachedViewById(R.id._2uj_res_0x7f0abb48);
        String string = getString(R.string.__res_0x7f11035d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Float.valueOf(maxFadeDuration)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        if (z) {
            String.valueOf(maxFadeDuration);
        }
    }

    public final void XV(String str) {
        NLETrackSlot selectedTrackSlot;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.s.getValue();
        if (interfaceC744940T3x != null && (selectedTrackSlot = HV().getNleEditorContext().getSelectedTrackSlot()) != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) selectedTrackSlot.LJJLIIIJILLIZJL())) != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(HV().getNleEditorContext());
            mapLIZ.put("save_type", str);
            String extra = selectedTrackSlot.getExtra("slot_extra_music_id");
            if (extra == null) {
                extra = "";
            }
            mapLIZ.put("music_id", extra);
            float f = 1000000;
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(nLESegmentAudioDynamicCast.getFadeInLength() / f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            mapLIZ.put("fade_in_value", str2);
            String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(nLESegmentAudioDynamicCast.getFadeOutLength() / f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            mapLIZ.put("fade_out_value", str3);
            mapLIZ.put("material_duration", String.valueOf(selectedTrackSlot.getDuration() / 1000));
            AdvancedEditMobHelperKt.LJJJJLI(interfaceC744940T3x, mapLIZ);
        }
    }

    public final void WV(int i, boolean z) {
        NLETrackSlot selectedTrackSlot;
        String str;
        InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.s.getValue();
        if (interfaceC744940T3x != null && (selectedTrackSlot = HV().getNleEditorContext().getSelectedTrackSlot()) != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(HV().getNleEditorContext());
            String extra = selectedTrackSlot.getExtra("slot_extra_music_id");
            if (extra == null) {
                extra = "";
            }
            mapLIZ.put("music_id", extra);
            if (z) {
                str = "fade_in";
            } else {
                str = "fade_out";
            }
            mapLIZ.put("fade_type", str);
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(HV().getMaxFadeDuration() * (i / 100))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            mapLIZ.put("fade_value", str2);
            mapLIZ.put("material_duration", String.valueOf(selectedTrackSlot.getDuration() / 1000));
            AdvancedEditMobHelperKt.LJIIJJI(interfaceC744940T3x, mapLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        HV().getShow().setValue(FragmentType.FADE);
        KV(_$_findCachedViewById(R.id.s8__res_0x7f0a7e68));
        String string = getString(R.string.__res_0x7f11032f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SV(string);
        IV();
        ((CircleSeekBar) _$_findCachedViewById(R.id.s8__res_0x7f0a7e68)).setDrawProgressText(false);
        YV(true);
        ((CircleSeekBar) _$_findCachedViewById(R.id.s8__res_0x7f0a7e68)).setOnSliderChangeListener(new AbstractC726330SUi() { // from class: X.0SMc
            @Override // X.AbstractC726330SUi
            public final String LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(this.LIZ.HV().getMaxFadeDuration() * (i / 100))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append('s');
                return StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC726330SUi
            public final void LIZJ(int i) {
                this.LIZ.HV().updateFadeInOut(i / 100, true, false);
                this.LIZ.HV().playRange();
                this.LIZ.JV();
                this.LIZ.WV(i, true);
                AudioDesalinationFragment audioDesalinationFragment = this.LIZ;
                AudioDesalinationFragment.ChangeType changeType = AudioDesalinationFragment.ChangeType.FADEIN;
                audioDesalinationFragment.getClass();
            }

            @Override // X.AbstractC726330SUi
            public final void LIZIZ(int i) {
                float f = i / 100;
                this.LIZ.HV().updateFadeInOut(f, true, false);
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id._2gu_res_0x7f0ab91b);
                String string2 = this.LIZ.getString(R.string.__res_0x7f11035d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{Float.valueOf(this.LIZ.HV().getMaxFadeDuration() * f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }

            @Override // X.AbstractC726330SUi
            public final void LIZLLL(float f, int i, int i2) {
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
                    String string2 = this.LIZ.getString(R.string.__res_0x7f11035e);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{Float.valueOf(this.LIZ.HV().getMaxFadeDuration() * (i2 / 100))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
                if (textView2 != null) {
                    textView2.setText("s");
                }
                if (i == 0) {
                    AudioDesalinationFragment audioDesalinationFragment = this.LIZ;
                    audioDesalinationFragment.TV(f, ((CircleSeekBar) this.LIZ._$_findCachedViewById(R.id.s8__res_0x7f0a7e68)).getHandleCenterRelativeY() + ((CircleSeekBar) this.LIZ._$_findCachedViewById(R.id.s8__res_0x7f0a7e68)).getHandleRadius(), audioDesalinationFragment._$_findCachedViewById(R.id.s8__res_0x7f0a7e68));
                } else {
                    AudioDesalinationFragment audioDesalinationFragment2 = this.LIZ;
                    audioDesalinationFragment2.UV(f, audioDesalinationFragment2._$_findCachedViewById(R.id.s8__res_0x7f0a7e68));
                }
            }
        });
        ((CircleSeekBar) _$_findCachedViewById(R.id.s9a)).setDrawProgressText(false);
        ZV(true);
        ((CircleSeekBar) _$_findCachedViewById(R.id.s9a)).setOnSliderChangeListener(new AbstractC726330SUi() { // from class: X.0SMd
            @Override // X.AbstractC726330SUi
            public final String LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(this.LIZ.HV().getMaxFadeDuration() * (i / 100))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append('s');
                return StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC726330SUi
            public final void LIZJ(int i) {
                this.LIZ.HV().updateFadeInOut(i / 100, false, false);
                this.LIZ.HV().playRange();
                this.LIZ.JV();
                this.LIZ.WV(i, false);
                AudioDesalinationFragment audioDesalinationFragment = this.LIZ;
                AudioDesalinationFragment.ChangeType changeType = AudioDesalinationFragment.ChangeType.FADEIN;
                audioDesalinationFragment.getClass();
            }

            @Override // X.AbstractC726330SUi
            public final void LIZIZ(int i) {
                float f = i / 100;
                this.LIZ.HV().updateFadeInOut(f, false, false);
                TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id._2uj_res_0x7f0abb48);
                String string2 = this.LIZ.getString(R.string.__res_0x7f11035d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{Float.valueOf(this.LIZ.HV().getMaxFadeDuration() * f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }

            @Override // X.AbstractC726330SUi
            public final void LIZLLL(float f, int i, int i2) {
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
                    String string2 = this.LIZ.getString(R.string.__res_0x7f11035e);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str = String.format(string2, Arrays.copyOf(new Object[]{Float.valueOf(this.LIZ.HV().getMaxFadeDuration() * (i2 / 100))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
                if (textView2 != null) {
                    textView2.setText("s");
                }
                if (i == 0) {
                    AudioDesalinationFragment audioDesalinationFragment = this.LIZ;
                    audioDesalinationFragment.TV(f, ((CircleSeekBar) this.LIZ._$_findCachedViewById(R.id.s9a)).getHandleCenterRelativeY() + ((CircleSeekBar) this.LIZ._$_findCachedViewById(R.id.s9a)).getHandleRadius(), audioDesalinationFragment._$_findCachedViewById(R.id.s9a));
                } else {
                    AudioDesalinationFragment audioDesalinationFragment2 = this.LIZ;
                    audioDesalinationFragment2.UV(f, audioDesalinationFragment2._$_findCachedViewById(R.id.s9a));
                }
            }
        });
        HV().getTrackSelectChangedEvent().observe(getViewLifecycleOwner(), new C0BIX(new ALambdaS901S0100000_17(this, 38)));
        HV().getSlotSelectChangedEvent().observe(getViewLifecycleOwner(), new C0BIX(new ALambdaS901S0100000_17(this, 39)));
        ALambdaS954S0100000_17 aLambdaS954S0100000_17 = new ALambdaS954S0100000_17(this, 1);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s8__res_0x7f0a7e68);
        ViewCompat.setAccessibilityDelegate(view_$_findCachedViewById, (AccessibilityDelegateCompat) aLambdaS954S0100000_17.invoke(view_$_findCachedViewById, Boolean.TRUE));
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.s9a);
        ViewCompat.setAccessibilityDelegate(view_$_findCachedViewById2, (AccessibilityDelegateCompat) aLambdaS954S0100000_17.invoke(view_$_findCachedViewById2, Boolean.FALSE));
    }
}
