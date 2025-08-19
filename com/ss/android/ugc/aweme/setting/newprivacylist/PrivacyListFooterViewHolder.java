package com.ss.android.ugc.aweme.setting.newprivacylist;

import X.C859180XgP;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS500S0100000_20;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezlist.ext.ui.loading.EzLoadingFooterViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class PrivacyListFooterViewHolder extends EzLoadingFooterViewHolder {
    public final int g;
    public final int h;

    @Override // com.bytedance.ies.ezlist.ext.ui.loading.EzLoadingFooterViewHolder
    public final int o2() {
        return this.h;
    }

    @Override // com.bytedance.ies.ezlist.ext.ui.loading.EzLoadingFooterViewHolder
    public final Integer m2() {
        return Integer.valueOf(this.g);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ConfigViewType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConfigViewType[] $VALUES;
        public static final ConfigViewType Empty;
        public static final ConfigViewType Error;

        public static EnumEntries<ConfigViewType> getEntries() {
            return $ENTRIES;
        }

        public static ConfigViewType[] values() {
            return (ConfigViewType[]) $VALUES.clone();
        }

        static {
            ConfigViewType configViewType = new ConfigViewType("Empty", 0);
            Empty = configViewType;
            ConfigViewType configViewType2 = new ConfigViewType("Error", 1);
            Error = configViewType2;
            ConfigViewType[] configViewTypeArr = {configViewType, configViewType2};
            $VALUES = configViewTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(configViewTypeArr);
        }

        public static ConfigViewType valueOf(String str) {
            return (ConfigViewType) Enum.valueOf(ConfigViewType.class, str);
        }

        public ConfigViewType(String str, int i) {
        }
    }

    public PrivacyListFooterViewHolder() {
        super(0);
        this.g = R.string.__res_0x7f11226e;
        this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.bytedance.ies.ezlist.ext.ui.loading.EzLoadingFooterViewHolder, com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-1, this.h));
        View viewP2 = p2(ConfigViewType.Empty, parent, m2(), null);
        View viewP22 = p2(ConfigViewType.Error, parent, this.e, this.f);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(parent.getContext());
        builderCreateDefaultBuilder.setEmptyView(viewP2);
        builderCreateDefaultBuilder.setErrorView(viewP22);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        return dmtStatusView;
    }

    public static View p2(ConfigViewType configViewType, View view, Integer num, AObjectS500S0100000_20 aObjectS500S0100000_20) {
        View viewInflate;
        TextView textView;
        int i = C859180XgP.LIZ[configViewType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d29fb, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                textView = (TextView) viewInflate;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d29fa, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            textView = (TextView) viewInflate;
        }
        if (num != null) {
            textView.setText(num.intValue());
        }
        if (aObjectS500S0100000_20 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(aObjectS500S0100000_20, 3754));
        }
        return viewInflate;
    }
}
