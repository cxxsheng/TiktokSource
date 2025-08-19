package com.bytedance.ies.ezlist.ext.ui.loading;

import X.C859170XgO;
import Y.ACListenerS57S0100000_20;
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
import com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class EzLoadingFooterViewHolder extends EzFooterViewHolder {
    public final int c;
    public final Integer d;
    public final Integer e;
    public final AObjectS500S0100000_20 f;

    public EzLoadingFooterViewHolder() {
        this(0);
    }

    public Integer m2() {
        return this.d;
    }

    public int o2() {
        return this.c;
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

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void i2() {
        DmtStatusView dmtStatusView;
        View view = this.itemView;
        if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null) {
            dmtStatusView.showError();
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void k2() {
        DmtStatusView dmtStatusView;
        View view = this.itemView;
        if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void j2(boolean z) {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2;
        if (z) {
            View view = this.itemView;
            if ((view instanceof DmtStatusView) && (dmtStatusView2 = (DmtStatusView) view) != null) {
                dmtStatusView2.reset(true);
                return;
            }
            return;
        }
        View view2 = this.itemView;
        if (!(view2 instanceof DmtStatusView) || (dmtStatusView = (DmtStatusView) view2) == null) {
            return;
        }
        dmtStatusView.showEmpty();
    }

    public EzLoadingFooterViewHolder(int i) {
        super(-1, true);
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        AObjectS500S0100000_20 aObjectS500S0100000_20 = new AObjectS500S0100000_20(this, 9);
        this.d = Integer.valueOf(R.string.__res_0x7f112c89);
        this.e = Integer.valueOf(R.string.__res_0x7f112c87);
        this.f = aObjectS500S0100000_20;
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-1, o2()));
        View viewL2 = l2(ConfigViewType.Empty, parent, m2(), null);
        View viewL22 = l2(ConfigViewType.Error, parent, this.e, this.f);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(parent.getContext());
        builderCreateDefaultBuilder.setEmptyView(viewL2);
        builderCreateDefaultBuilder.setErrorView(viewL22);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        return dmtStatusView;
    }

    public static View l2(ConfigViewType configViewType, View view, Integer num, AObjectS500S0100000_20 aObjectS500S0100000_20) {
        View viewInflate;
        TextView textView;
        int i = C859170XgO.LIZ[configViewType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d0fe2, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                textView = (TextView) viewInflate;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d0fe1, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            textView = (TextView) viewInflate;
        }
        if (num != null) {
            textView.setText(num.intValue());
        }
        if (aObjectS500S0100000_20 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS57S0100000_20(aObjectS500S0100000_20, 201));
        }
        return viewInflate;
    }
}
