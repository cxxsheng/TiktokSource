package com.ss.android.ugc.aweme.tools.infini.text.view;

import X.AbstractC1380720lvP;
import X.C2283008qH;
import X.C744510T2g;
import X.C744530T2i;
import X.C744540T2j;
import X.InterfaceC2165008Tl;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniNewTextTemplateListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LifecycleOwner a;
    public final InterfaceC2165008Tl b;
    public final int c;
    public final LiveData<Pair<Integer, Integer>> d;
    public final Function1<Effect, Unit> e;
    public final List<Effect> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.f).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 1001;
        }
        if (i == ((ArrayList) this.f).size() - 1) {
            return 1002;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0T2l
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) != 1001 && this.LIZ.getItemViewType(i) != 1002) {
                        return 1;
                    }
                    return ((GridLayoutManager) layoutManager).getSpanCount();
                }
            });
        }
    }

    public final void LLLLIL(List<? extends Effect> list) {
        if (list != null && (!list.isEmpty())) {
            ((ArrayList) this.f).clear();
            ((ArrayList) this.f).add(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null));
            ((ArrayList) this.f).addAll(list);
            ((ArrayList) this.f).add(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(final RecyclerView.ViewHolder holder, final int i) {
        String str;
        UrlModel icon_url;
        List<String> url_list;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof C744540T2j) && (holder instanceof C744510T2g)) {
            final Effect effect = (Effect) ((ArrayList) this.f).get(i);
            final InterfaceC2165008Tl interfaceC2165008Tl = this.b;
            C744510T2g c744510T2g = (C744510T2g) holder;
            c744510T2g.c.setVisibility(8);
            c744510T2g.d.cancel();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.08Tk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2164908Tk.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [X.0T2f] */
                public static void LIZ(ViewOnClickListenerC2164908Tk viewOnClickListenerC2164908Tk, View view) {
                    String simpleName;
                    InterfaceC2165008Tl interfaceC2165008Tl2 = interfaceC2165008Tl;
                    if (interfaceC2165008Tl2 != 0) {
                        int i2 = this.c;
                        int i3 = i - 1;
                        Effect effect2 = effect;
                        final RecyclerView.ViewHolder viewHolder = holder;
                        interfaceC2165008Tl2.LJIJJLI(effect2, i2, i3, new InterfaceC740770Suu() { // from class: X.0T2f
                            @Override // X.InterfaceC740770Suu
                            public final void onLoading() {
                                C744510T2g c744510T2g2 = (C744510T2g) viewHolder;
                                c744510T2g2.c.setVisibility(0);
                                c744510T2g2.d.start();
                            }

                            @Override // X.InterfaceC740770Suu
                            public final void LIZJ() {
                                C744510T2g c744510T2g2 = (C744510T2g) viewHolder;
                                c744510T2g2.c.setVisibility(8);
                                c744510T2g2.d.cancel();
                            }
                        });
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2164908Tk.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.v.InfiniNewTextTemplateListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_text_view_InfiniNewTextTemplateListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            C744510T2g c744510T2g2 = (C744510T2g) holder;
            c744510T2g2.a.setVisibility(0);
            if (effect != null && (icon_url = effect.getIcon_url()) != null && (url_list = icon_url.getUrl_list()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list);
            } else {
                str = null;
            }
            AVFrescoHelper.bindImage(c744510T2g2.a, str, new AbstractC1380720lvP() { // from class: X.0lvO
            });
            SimpleDraweeView simpleDraweeView = c744510T2g2.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(effect.getName());
            sb.append(holder.itemView.getContext().getString(R.string.__res_0x7f110e92));
            simpleDraweeView.setContentDescription(StringBuilderCache.release(sb));
            this.d.observe(this.a, new C2283008qH(new ALambdaS68S0201000_17(this, i, holder, 11)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1001) {
            if (i != 1002) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e97, parent, false);
                int i2 = C744530T2i.LIZ;
                int i3 = ((parent.getResources().getDisplayMetrics().widthPixels - (C744530T2i.LIZ * 4)) - C744530T2i.LIZJ) / 4;
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                layoutParams.width = i3;
                layoutParams.height = i3;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C744510T2g(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            final LinearLayout linearLayout = new LinearLayout(parent.getContext());
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, (int) UIUtils.dip2Px(context, 16.0f)));
            return new RecyclerView.ViewHolder(linearLayout) { // from class: X.0T2j
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(linearLayout);
                    Intrinsics.checkNotNullParameter(linearLayout, "view");
                }
            };
        }
        final LinearLayout linearLayout2 = new LinearLayout(parent.getContext());
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new ViewGroup.LayoutParams(-1, (int) UIUtils.dip2Px(context2, 0.5f)));
        return new RecyclerView.ViewHolder(linearLayout2) { // from class: X.0T2j
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(linearLayout2);
                Intrinsics.checkNotNullParameter(linearLayout2, "view");
            }
        };
    }

    public InfiniNewTextTemplateListAdapter(LifecycleOwner lifecycleOwner, InterfaceC2165008Tl interfaceC2165008Tl, int i, MutableLiveData selectPosition, Function1 mobFunc) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        Intrinsics.checkNotNullParameter(mobFunc, "mobFunc");
        this.a = lifecycleOwner;
        this.b = interfaceC2165008Tl;
        this.c = i;
        this.d = selectPosition;
        this.e = mobFunc;
        this.f = new ArrayList();
    }
}
