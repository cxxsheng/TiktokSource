package com.ss.android.ugc.aweme.shortvideo.payment.view;

import X.C06AR;
import X.C0G0D;
import X.C1383360lzf;
import Y.ACListenerS16S0200000_2;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ixigua.utility.UtilityKotlinExtentionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class PaymentSettingHistoryItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final MutableLiveData<Set<String>> a;
    public final Function0<Unit> b;
    public final int c;
    public final String d;
    public final List<Object> e;
    public boolean f;

    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.view.PaymentSettingHistoryItemAdapter$onCreateViewHolder$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass3(Object obj) {
            super(0, obj, PaymentSettingHistoryItemAdapter.class, "startLoadMore", "startLoadMore()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PaymentSettingHistoryItemAdapter paymentSettingHistoryItemAdapter = (PaymentSettingHistoryItemAdapter) this.receiver;
            if (paymentSettingHistoryItemAdapter.f) {
                paymentSettingHistoryItemAdapter.b.invoke();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (((ArrayList) this.e).get(i) instanceof Aweme) {
            return 0;
        }
        return this.c;
    }

    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.view.PaymentSettingHistoryItemAdapter$onCreateViewHolder$2, reason: invalid class name */
    /* loaded from: classes12.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Pair<? extends Boolean, ? extends Boolean>> {
        public AnonymousClass2(Object obj) {
            super(1, obj, PaymentSettingHistoryItemAdapter.class, "isItemSelect", "isItemSelect(Ljava/lang/String;)Lkotlin/Pair;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Pair<Boolean, Boolean> invoke(String p0) {
            boolean zContains;
            Intrinsics.checkNotNullParameter(p0, "p0");
            PaymentSettingHistoryItemAdapter paymentSettingHistoryItemAdapter = (PaymentSettingHistoryItemAdapter) this.receiver;
            paymentSettingHistoryItemAdapter.getClass();
            Set<String> value = paymentSettingHistoryItemAdapter.a.getValue();
            boolean z = false;
            if (value != null) {
                zContains = value.contains(p0);
            } else {
                zContains = false;
            }
            Set<String> value2 = paymentSettingHistoryItemAdapter.a.getValue();
            if (value2 != null && value2.size() >= 5) {
                z = true;
            }
            return new Pair<>(Boolean.valueOf(zContains), Boolean.valueOf(z));
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.view.PaymentSettingHistoryItemAdapter$onCreateViewHolder$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<C1383360lzf, String, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, PaymentSettingHistoryItemAdapter.class, "onItemSelectListener", "onItemSelectListener(Lcom/ss/android/ugc/aweme/shortvideo/payment/view/ItemViewHolder;Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C1383360lzf c1383360lzf, String str) {
            invoke2(c1383360lzf, str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1383360lzf p0, String p1) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            PaymentSettingHistoryItemAdapter paymentSettingHistoryItemAdapter = (PaymentSettingHistoryItemAdapter) this.receiver;
            paymentSettingHistoryItemAdapter.getClass();
            Set<String> value = paymentSettingHistoryItemAdapter.a.getValue();
            if (value == null) {
                value = new LinkedHashSet<>();
            }
            int size = value.size();
            if (value.contains(p1)) {
                value.remove(p1);
                String str = paymentSettingHistoryItemAdapter.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemSelectListener remove select for ");
                sb.append(p1);
                ALog.i(str, StringBuilderCache.release(sb));
            } else {
                if (value.size() >= 5) {
                    ALog.i(paymentSettingHistoryItemAdapter.d, "onItemSelectListener add full");
                    CreativeStyleToastFactory.LIZLLL(p0.a.getContext(), "已达绑定上限", CreativeStyleToastFactory.ToastScene.PUBLISH);
                    return;
                }
                value.add(p1);
                String str2 = paymentSettingHistoryItemAdapter.d;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onItemSelectListener add select for ");
                sb2.append(p1);
                ALog.i(str2, StringBuilderCache.release(sb2));
            }
            paymentSettingHistoryItemAdapter.a.setValue(value);
            p0.h2(p1);
            List<Object> list = paymentSettingHistoryItemAdapter.e;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof Aweme) && Intrinsics.areEqual(((Aweme) next).getAid(), p1)) {
                    arrayList.add(next);
                }
            }
            if (value.size() >= 5 || size >= 5 || arrayList.size() > 1) {
                paymentSettingHistoryItemAdapter.notifyDataSetChanged();
            }
            String str3 = paymentSettingHistoryItemAdapter.d;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onItemSelectListener after result: size=");
            Set<String> value2 = paymentSettingHistoryItemAdapter.a.getValue();
            String strJoinToString$default = null;
            if (value2 != null) {
                numValueOf = Integer.valueOf(value2.size());
            } else {
                numValueOf = null;
            }
            sb3.append(numValueOf);
            sb3.append(", select=");
            Set<String> value3 = paymentSettingHistoryItemAdapter.a.getValue();
            if (value3 != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(value3, null, null, null, 0, null, null, 63, null);
            }
            sb3.append(strJoinToString$default);
            ALog.i(str3, StringBuilderCache.release(sb3));
        }
    }

    public PaymentSettingHistoryItemAdapter(MutableLiveData<Set<String>> selectItem, Function0<Unit> loadMoreCallback) {
        Intrinsics.checkNotNullParameter(selectItem, "selectItem");
        Intrinsics.checkNotNullParameter(loadMoreCallback, "loadMoreCallback");
        this.a = selectItem;
        this.b = loadMoreCallback;
        this.c = 1;
        this.d = "PaymentSettingHistoryItemAdapter";
        this.e = new ArrayList();
        this.f = true;
    }

    public final void LLLLIL(List<? extends Aweme> list, boolean z) {
        this.f = z;
        List<Object> list2 = this.e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof Aweme) {
                arrayList.add(obj);
            }
        }
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(arrayList);
        if (list != null) {
            ((ArrayList) this.e).addAll(list);
        }
        ((ArrayList) this.e).add("loading_view");
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2787, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1383360lzf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AnonymousClass2(this), new AnonymousClass1(this));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2785, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new LoadingViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new AnonymousClass3(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        UrlModel cover;
        long diggCount;
        String title;
        String aid;
        Long lValueOf;
        Video video;
        AwemeStatistics statistics;
        Video video2;
        GenericDraweeHierarchy genericDraweeHierarchy;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = ((ArrayList) this.e).get(i);
        if ((holder instanceof C1383360lzf) && (obj instanceof Aweme)) {
            C1383360lzf c1383360lzf = (C1383360lzf) holder;
            Aweme aweme = (Aweme) obj;
            c1383360lzf.getClass();
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setCornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DraweeView draweeView = (DraweeView) c1383360lzf.d.getValue();
            if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                genericDraweeHierarchy.setRoundingParams(roundingParams);
            }
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) c1383360lzf.d.getValue();
            String aid2 = null;
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                cover = video2.getCover();
            } else {
                cover = null;
            }
            AVFrescoHelper.bindImage(simpleDraweeView, cover);
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            TextView textView = (TextView) c1383360lzf.i.getValue();
            if (textView != null) {
                textView.setText(C06AR.LIZ(diggCount));
            }
            if (aweme != null) {
                title = aweme.getDesc();
            } else {
                title = null;
            }
            if (((title == null || title.length() == 0) && (aweme == null || (title = aweme.getTitle()) == null)) || title.length() == 0) {
                title = "无标题";
            }
            TextView textView2 = (TextView) c1383360lzf.f.getValue();
            if (textView2 != null) {
                textView2.setText(title);
            }
            TextView textView3 = (TextView) c1383360lzf.g.getValue();
            if (textView3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    lValueOf = Long.valueOf(video.getDuration());
                } else {
                    lValueOf = null;
                }
                long jLJII = C0G0D.LJII(lValueOf);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toMinutes(jLJII) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(jLJII))), Long.valueOf(timeUnit.toSeconds(jLJII) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(jLJII)))}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append('(');
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                sb.append(aid2);
                sb.append(')');
                textView3.setText(StringBuilderCache.release(sb));
            }
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c1383360lzf.h2(aid);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1383360lzf.a, new ACListenerS16S0200000_2(c1383360lzf, aweme, 1068));
            return;
        }
        if (!(holder instanceof LoadingViewHolder)) {
            return;
        }
        LoadingViewHolder loadingViewHolder = (LoadingViewHolder) holder;
        if (this.f) {
            loadingViewHolder.a.invoke();
            View view = (View) loadingViewHolder.b.getValue();
            if (view != null) {
                UtilityKotlinExtentionsKt.setVisibilityGone(view);
            }
            View view2 = (View) loadingViewHolder.c.getValue();
            if (view2 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.setVisibilityVisible(view2);
            return;
        }
        View view3 = (View) loadingViewHolder.b.getValue();
        if (view3 != null) {
            UtilityKotlinExtentionsKt.setVisibilityVisible(view3);
        }
        View view4 = (View) loadingViewHolder.c.getValue();
        if (view4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.setVisibilityGone(view4);
    }
}
