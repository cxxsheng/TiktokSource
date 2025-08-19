package com.ss.android.ugc.aweme.memories.ui.adaptor;

import Y.ACListenerS17S0201000_29;
import Y.ACListenerS9S0201000_16;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class MemoriesListViewHolder extends MemoriesBaseViewHolder {
    public static final /* synthetic */ int k = 0;
    public final View c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final String i;
    public final String j;

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final SmartImageView getCoverView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final ImageView o2() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesListViewHolder(View mItemView) {
        super(mItemView);
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        this.c = mItemView;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 548));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 546));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 547));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 550));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 549));
        String string = mItemView.getContext().getString(R.string.__res_0x7f1123aa);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.i = string;
        String string2 = mItemView.getContext().getString(R.string.__res_0x7f1123a9);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.j = string2;
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void j2(MemoriesAdapter memoriesAdapter, Memento memento, int i) {
        float fIntValue;
        String str;
        Integer num;
        Intrinsics.checkNotNullParameter(memento, "memento");
        if (MementoExtKt.isVideo(memento)) {
            Object value = this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(0);
            Lazy lazy = MemoUtils.LIZ;
            Aweme playerAweme = memento.getPlayerAweme();
            if (playerAweme != null && (num = playerAweme.duration) != null) {
                fIntValue = num.intValue() / 1000.0f;
            } else {
                fIntValue = 0.0f;
            }
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fIntValue % 60.0f, 1.0f);
            float f = fIntValue / 60.0f;
            int i2 = ((int) f) / 60;
            float f2 = f % 60.0f;
            if (i2 == 0) {
                str = String.format(Locale.CHINA, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) f2), Integer.valueOf((int) fCoerceAtLeast)}, 2));
            } else {
                str = String.format(Locale.CHINA, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf((int) f2), Integer.valueOf((int) fCoerceAtLeast)}, 3));
            }
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Object value2 = this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText(str);
        } else {
            Object value3 = this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((View) value3).setVisibility(8);
        }
        h2(memento);
        p2(memoriesAdapter, memento, i);
    }

    public final void p2(MemoriesAdapter memoriesAdapter, Memento item, int i) {
        String str;
        String str2;
        String str3;
        if (memoriesAdapter == null) {
            return;
        }
        if (memoriesAdapter.g) {
            o2().setVisibility(0);
            Intrinsics.checkNotNullParameter(item, "item");
            if (CollectionsKt___CollectionsKt.indexOf(memoriesAdapter.LLLLL(), item) + 1 > 0) {
                View view = this.c;
                String string = view.getContext().getString(R.string.__res_0x7f11239c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object[] objArr = new Object[1];
                if (MementoExtKt.isVideo(item)) {
                    str3 = this.i;
                } else {
                    str3 = this.j;
                }
                objArr[0] = str3;
                String str4 = String.format(string, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                view.setContentDescription(str4);
                o2().setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f080676));
            } else {
                View view2 = this.c;
                String string2 = view2.getContext().getString(R.string.__res_0x7f1123ac);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Object[] objArr2 = new Object[1];
                if (MementoExtKt.isVideo(item)) {
                    str2 = this.i;
                } else {
                    str2 = this.j;
                }
                objArr2[0] = str2;
                String str5 = String.format(string2, Arrays.copyOf(objArr2, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                view2.setContentDescription(str5);
                o2().setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f080bb0));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS17S0201000_29(memoriesAdapter, item, i, 0));
            return;
        }
        View view3 = this.c;
        if (MementoExtKt.isVideo(item)) {
            str = this.i;
        } else {
            str = this.j;
        }
        view3.setContentDescription(str);
        o2().setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS9S0201000_16(memoriesAdapter, i, this, 5));
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void i2(MemoriesAdapter memoriesAdapter, Memento memento, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(memento, "memento");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.contains("payload_update_select_status")) {
            p2(memoriesAdapter, memento, i);
        }
    }
}
