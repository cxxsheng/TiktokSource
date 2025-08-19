package com.ss.android.ugc.aweme.profile.tab.adapter.mixlist;

import X.C0DWI;
import X.C0DWR;
import X.C0DWS;
import X.C0DZ9;
import X.C1490620omf;
import X.C1DY7;
import X.C2227308hI;
import X.C550070Lb0;
import X.InterfaceC1220630hlC;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.playlet.experiment.ProfileMixTabNewMixSetting;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.adapter.AmeDecorationStaggeredV2;
import com.ss.android.ugc.aweme.profile.model.MediaMixList;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS26S0500000_13;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS91S0400000_13;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MediaMixListViewHolder extends C0DZ9<MediaMixListViewHolder, Object> implements InterfaceC1220630hlC {
    public final float b;
    public final float c;
    public final int d;
    public CombineMixListResponse e;
    public MediaPlayletList f;
    public MediaMixAdapter g;
    public final RecyclerView h;
    public final ViewStub i;
    public final ViewStub j;
    public final ScrollToOpenLayout k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public View f11846m;
    public boolean n;
    public String o;
    public String p;
    public String q;
    public String r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public MediaMixList f11847t;
    public MediaPlayletList u;
    public LifecycleOwner v;

    @Override // X.C0DZ9, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1220630hlC
    public final void LJII() {
        withState(i2(), new ALambdaS912S0100000_28(this, 345));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onCreate() {
        super.onCreate();
        this.k.setOnScrollToEndListener(this);
    }

    public final void onViewAttachedToWindow() {
        if (this.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    public final void j2() {
        View view = this.f11846m;
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xnd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xne);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6__res_0x7f0a1f58);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    public final List<Object> h2() {
        List<MixStruct> listLJJLIIIJLJLI;
        List<SeriesStructV2> listLJJLIIIJLJLI2;
        List<SeriesStructV2> listLJJLIIIJLJLI3;
        List<MixStruct> listLJJLIIIJLJLI4;
        List<SeriesStructV2> listLJJLIIIJLJLI5;
        ArrayList arrayList = new ArrayList();
        CombineMixListResponse combineMixListResponse = this.e;
        if (combineMixListResponse != null && combineMixListResponse.hasEntrance()) {
            arrayList.add(combineMixListResponse);
        }
        if (o2()) {
            arrayList.add(new Object() { // from class: X.16KZ
            });
        }
        MediaPlayletList mediaPlayletList = this.f;
        if (mediaPlayletList != null && (listLJJLIIIJLJLI5 = mediaPlayletList.LJJLIIIJLJLI()) != null) {
            arrayList.addAll(listLJJLIIIJLJLI5);
        }
        if (!((C1490620omf) ProfileMixTabNewMixSetting.LIZIZ.getValue()).LIZJ()) {
            MediaMixList mediaMixList = this.f11847t;
            if (mediaMixList != null && (listLJJLIIIJLJLI4 = mediaMixList.LJJLIIIJLJLI()) != null) {
                arrayList.addAll(listLJJLIIIJLJLI4);
            }
            MediaPlayletList mediaPlayletList2 = this.u;
            if (mediaPlayletList2 != null && (listLJJLIIIJLJLI3 = mediaPlayletList2.LJJLIIIJLJLI()) != null) {
                arrayList.addAll(listLJJLIIIJLJLI3);
            }
        } else {
            MediaPlayletList mediaPlayletList3 = this.u;
            if (mediaPlayletList3 != null && (listLJJLIIIJLJLI2 = mediaPlayletList3.LJJLIIIJLJLI()) != null) {
                arrayList.addAll(listLJJLIIIJLJLI2);
            }
            MediaMixList mediaMixList2 = this.f11847t;
            if (mediaMixList2 != null && (listLJJLIIIJLJLI = mediaMixList2.LJJLIIIJLJLI()) != null) {
                arrayList.addAll(listLJJLIIIJLJLI);
                return arrayList;
            }
        }
        return arrayList;
    }

    public final MediaMixListViewModel i2() {
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 371);
        C0DWI proxy = getProxy();
        if (proxy != null) {
            C0DWS c0dwsLIZ = C0DWR.LIZ(this.a, proxy.getStore());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(MediaMixListViewHolder.class.getName());
            sb.append('_');
            sb.append(MediaMixListViewModel.class.getName());
            JediViewModel jediViewModel = (JediViewModel) c0dwsLIZ.LIZ(StringBuilderCache.release(sb), MediaMixListViewModel.class);
            MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(MediaMixListViewModel.class);
            if (middlewareBindingCreate != null) {
                middlewareBindingCreate.binding(jediViewModel);
            }
            jediViewModel.initialize(aLambdaS932S0100000_48);
            return (MediaMixListViewModel) jediViewModel;
        }
        throw new IllegalStateException("proxy not bound to viewHolder yet");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o2() {
        /*
            r6 = this;
            java.lang.String r1 = r6.o
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            r4 = 1
            if (r0 == 0) goto L67
            int r0 = r0.getMixCreatePermission()
            if (r0 != r4) goto L67
            com.ss.android.ugc.aweme.profile.model.MediaMixList r0 = r6.f11847t
            if (r0 == 0) goto L54
            java.util.List r0 = r0.LJJLIIIJLJLI()
            if (r0 == 0) goto L54
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L35:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r0
            boolean r0 = X.C1699130uCy.LJIJJLI(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L35
            r3.add(r1)
            goto L35
        L4e:
            int r0 = r3.size()
            if (r0 > 0) goto L66
        L54:
            com.ss.android.ugc.aweme.profile.model.MediaPlayletList r0 = r6.u
            if (r0 == 0) goto L67
            java.util.List r0 = r0.LJJLIIIJLJLI()
            if (r0 == 0) goto L67
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r4) goto L67
        L66:
            r5 = 1
        L67:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder.o2():boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaMixListViewHolder(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b1f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        UIUtils.dip2Px(parent.getContext(), 12.0f);
        this.b = UIUtils.dip2Px(parent.getContext(), 2.0f);
        this.c = UIUtils.dip2Px(parent.getContext(), 3.0f);
        Lazy<Integer> lazy = AmeDecorationStaggeredV2.b;
        this.d = C1DY7.LIZ();
        PostLayoutType postLayoutType = PostLayoutType.triplex;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ox0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qod);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rf1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wy__res_0x7f0a9619);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (ScrollToOpenLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_x_res_0x7f0acaa6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.o = "";
        this.p = "";
        recyclerView.setPadding(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (layoutParams != null) {
            layoutParams.height = (int) UIUtils.dip2Px(this.itemView.getContext(), 60.0f);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
        View view = this.itemView;
        ViewGroup.LayoutParams layoutParams3 = recyclerView.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.height = (int) UIUtils.dip2Px(this.itemView.getContext(), 60.0f);
            layoutParams2 = layoutParams3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
    }

    public final void l2(ViewGroup viewGroup, Object obj) {
        if (viewGroup == null) {
            return;
        }
        if (obj instanceof CombineMixListResponse) {
            withState(i2(), new ALambdaS511S0200000_38((CombineMixListResponse) obj, viewGroup, 115));
        } else if (obj instanceof MixStruct) {
            k2((MixStruct) obj, viewGroup);
        } else {
            if (!(obj instanceof SeriesStructV2)) {
                return;
            }
            m2(viewGroup, (SeriesStructV2) obj);
        }
    }

    public final void k2(MixStruct item, View view) {
        TextView textView;
        AppCompatTextView appCompatTextView;
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rev);
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yfb);
        } else {
            textView = null;
        }
        if (view != null && (appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uzk)) != null) {
            C550070Lb0.LIZ(item, appCompatTextView);
        }
        withState(i2(), new ALambdaS26S0500000_13(item, this, textView, imageView, view, 1));
        i2().Zk1(item, this.s);
    }

    public final void m2(View view, SeriesStructV2 item) {
        TextView textView;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rev);
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yfb);
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f085061));
            }
        } else {
            textView = null;
        }
        try {
            if (TiktokSkinHelper.isNightMode()) {
                urlModel = item.darkIconUrl;
            } else {
                urlModel = item.lightIconUrl;
            }
            if (urlModel != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.mixlist.MediaMixListViewHolder", "onBindPlaylet", "java/lang/Exception", ProfileManager.VERSION);
        }
        withState(i2(), new ALambdaS91S0400000_13(textView, item, view, this, 8));
    }
}
