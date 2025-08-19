package com.ss.android.ugc.aweme.favorites.viewholder;

import X.C094Z;
import X.C1972707hK;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes28.dex */
public class MediaMixBaseViewHolder extends JediSimpleViewHolder<Object> {
    public int a;
    public final Lazy b;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public void onBind(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaMixBaseViewHolder(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3303, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MediaMixAndNewMixListViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 84));
    }

    public final void j2(String statTvStr) {
        Intrinsics.checkNotNullParameter(statTvStr, "statTvStr");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yzo);
        textView.setVisibility(0);
        textView.setText(statTvStr);
        C094Z.LIZLLL(textView, 13.0f, 1.15f, 1.3f);
    }

    public final void k2(long j) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3xl_res_0x7f0ac215);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rf8);
        if (j > 0) {
            Intrinsics.checkNotNull(textView);
            m2((int) UIUtils.dip2Px(textView.getContext(), 16.0f), textView);
            textView.setVisibility(0);
            textView.setText(this.itemView.getResources().getString(R.string.__res_0x7f11578b, Long.valueOf(j)));
        } else {
            Intrinsics.checkNotNull(textView);
            m2((int) UIUtils.dip2Px(textView.getContext(), 0.0f), textView);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            textView.setVisibility(4);
            textView.setText("");
        }
        C094Z.LIZLLL(textView, 10.0f, 1.15f, 1.3f);
    }

    public final void l2(String searchKeyword) {
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        String strLLLI = ISearchService.Companion.LIZ(ISearchService.LIZ).LLLI();
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(strLLLI);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "search_compilation_page");
        eventMapBuilder.appendParam("token_type", "video_compilation");
        eventMapBuilder.appendParam("search_id", strLLLI);
        eventMapBuilder.appendParam("search_keyword", searchKeyword);
        eventMapBuilder.appendParam("log_pb", strLIZIZ);
        eventMapBuilder.appendParam("is_aladdin", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.MediaMixBaseViewHolder", "mobSearchResultClick", "(Ljava/lang/String;)V", "0");
    }

    public final void m2(int i, View v) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(v, "v");
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginEnd(i);
        }
    }

    public final void i2(Drawable drawable, String mixName) {
        Intrinsics.checkNotNullParameter(mixName, "mixName");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        textView.setText(mixName);
        C094Z.LIZLLL(textView, 15.0f, 1.15f, 1.3f);
        textView.setCompoundDrawables(drawable, null, null, null);
        textView.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.itemView.getContext(), 2.0f));
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        Drawable drawable2 = (Drawable) ArraysKt___ArraysKt.firstOrNull(compoundDrawables);
        if (drawable2 != null) {
            Drawable drawableMutate = drawable2.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            if (C094Z.LIZ(drawableMutate, null, null, 15)) {
                textView.setCompoundDrawables(drawableMutate, null, null, null);
            }
        }
    }

    public final String h2(String enterFrom, String str, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (this.a == 2) {
            String uid = AccountProxyService.userService().getCurUser().getUid();
            if (!TextUtils.isEmpty(uid) && TextUtils.equals(uid, str)) {
                return "personal_homepage";
            }
            return "others_homepage";
        }
        if (!z) {
            return "favourite";
        }
        return enterFrom;
    }
}
