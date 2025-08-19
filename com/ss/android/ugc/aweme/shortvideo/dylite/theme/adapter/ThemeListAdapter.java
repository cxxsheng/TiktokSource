package com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter;

import X.C0R2M;
import X.C0R2S;
import X.C0R2W;
import X.C0R66;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import Y.ACListenerS9S0201000_16;
import Y.AObjectS73S0200000_16;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ThemeListAdapter extends RecyclerView.Adapter<C0R2W> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final FragmentActivity a;
    public final ObjectContainer b;
    public final int c;
    public List<C0R2S> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public Function1<? super Integer, Unit> g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C0R2S> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThemeListAdapter.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThemeListAdapter.class, "themeViewModel", "getThemeViewModel()Lcom/ss/android/ugc/aweme/shortvideo/dylite/theme/ThemeTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4454, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0R2W(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0R2S c0r2s;
        String str;
        C0R2S c0r2s2;
        C0R2S c0r2s3;
        C0R2W holder = (C0R2W) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C0R2S> list = this.d;
        if (list != null && (c0r2s3 = list.get(i)) != null) {
            c0r2s3.LJFF = i;
        }
        List<C0R2S> list2 = this.d;
        if (list2 != null && (c0r2s2 = list2.get(i)) != null) {
            c0r2s2.LJI = this.c;
        }
        List<C0R2S> list3 = this.d;
        String str2 = null;
        if (list3 != null) {
            c0r2s = list3.get(i);
        } else {
            c0r2s = null;
        }
        TextView textView = holder.b;
        if (c0r2s != null) {
            str = c0r2s.LIZJ;
        } else {
            str = null;
        }
        textView.setText(str);
        SimpleDraweeView simpleDraweeView = holder.a;
        if (c0r2s != null) {
            str2 = c0r2s.LIZLLL;
        }
        AVFrescoHelper.bindImage(simpleDraweeView, str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0201000_16(holder, i, this, 9));
        ((C0R2M) this.f.getValue(this, h[1])).UF().observe(C0R66.LJIIIIZZ(this.b, this.a), new AObjectS73S0200000_16(holder, c0r2s, 0));
    }

    public ThemeListAdapter(FragmentActivity activity, ObjectContainer diContainer, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = diContainer;
        this.c = i;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, C0R2M.class);
        this.g = AFLambdaS365S0000000_12.get$arr$(690);
    }
}
