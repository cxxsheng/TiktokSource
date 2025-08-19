package com.ss.android.ugc.aweme.video.hashtag;

import X.AbstractC1367260lZh;
import X.C0U35;
import X.C0U4F;
import X.C755570Tdg;
import X.InterfaceC766410TvA;
import X.InterfaceC766420TvB;
import Y.ACListenerS31S0200000_18;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public class HorizontalHashTagListAdapter extends AbstractC1367260lZh<C0U4F> {
    public final InterfaceC766420TvB o;
    public final Function2<Integer, AVChallenge, Unit> p;
    public final int q;
    public final EditReportModel r;
    public final String s;

    @Override // X.AbstractC1367000lZH
    public int getBasicItemViewType(int i) {
        return ((C0U4F) this.f3277m.get(i)).LIZIZ;
    }

    @Override // X.AbstractC1367000lZH
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 4) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e61, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            final InterfaceC766420TvB interfaceC766420TvB = this.o;
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC766420TvB) { // from class: X.0U35
                public final View a;
                public final View b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kih);
                    this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kid);
                    this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kie);
                }
            };
        }
        int i3 = HorizontalHashTagListViewHolder.f;
        ALambdaS955S0100000_18 aLambdaS955S0100000_18 = new ALambdaS955S0100000_18(this, 47);
        int i4 = this.q;
        EditReportModel editReportModel = this.r;
        String str = this.s;
        if (i4 == 0) {
            i2 = R.layout.__res_0x7f0d1e94;
        } else {
            i2 = R.layout.__res_0x7f0d1e0b;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new HorizontalHashTagListViewHolder(parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, aLambdaS955S0100000_18, i4, editReportModel, str);
    }

    @Override // X.AbstractC1367000lZH
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        int i2;
        String string;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (viewHolder instanceof HorizontalHashTagListViewHolder) {
            HorizontalHashTagListViewHolder horizontalHashTagListViewHolder = (HorizontalHashTagListViewHolder) viewHolder;
            Object obj = this.f3277m.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C0U4F hashTagItem = (C0U4F) obj;
            horizontalHashTagListViewHolder.getClass();
            Intrinsics.checkNotNullParameter(hashTagItem, "hashTagItem");
            String challengeName = hashTagItem.LIZ.getChallengeName();
            Intrinsics.checkNotNull(challengeName);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (!StringsKt__StringsJVMKt.startsWith$default(challengeName, "#", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(challengeName);
                challengeName = StringBuilderCache.release(sb);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(horizontalHashTagListViewHolder.itemView, R.id.kij)).setText(challengeName);
            View textView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(horizontalHashTagListViewHolder.itemView, R.id.kij);
            Intrinsics.checkNotNullParameter(textView, "textView");
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(horizontalHashTagListViewHolder.itemView, R.id.kid);
            int i3 = 8;
            if (hashTagItem.LJ > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(horizontalHashTagListViewHolder.itemView, R.id.kqu);
            if (hashTagItem.LJ == -2) {
                i3 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i3);
            int i4 = hashTagItem.LJ;
            if (i4 > 0) {
                if (horizontalHashTagListViewHolder.b == 0) {
                    if (i4 == R.drawable.__res_0x7f08334b) {
                        i4 = R.drawable.__res_0x7f08334c;
                    } else if (i4 == R.drawable.__res_0x7f08334e) {
                        i4 = R.drawable.__res_0x7f08334f;
                    }
                } else if (i4 == R.drawable.__res_0x7f08334b) {
                    i4 = R.drawable.__res_0x7f08334d;
                } else if (i4 == R.drawable.__res_0x7f08334e) {
                    i4 = R.drawable.__res_0x7f083350;
                }
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(horizontalHashTagListViewHolder.itemView, R.id.kid)).setImageResource(i4);
            }
            if (hashTagItem.LJ == -2) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(horizontalHashTagListViewHolder.itemView, R.id.kq4)).setTypeface(C755570Tdg.LIZLLL(horizontalHashTagListViewHolder.itemView.getContext()));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(horizontalHashTagListViewHolder.itemView, R.id.kq4)).setText(horizontalHashTagListViewHolder.itemView.getContext().getString(R.string.__res_0x7f113978));
            }
            String string2 = horizontalHashTagListViewHolder.itemView.getResources().getString(R.string.__res_0x7f117240);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str = hashTagItem.LJII;
            if (Intrinsics.areEqual(str, "hot")) {
                string = horizontalHashTagListViewHolder.itemView.getResources().getString(R.string.__res_0x7f1171fb);
            } else if (Intrinsics.areEqual(str, "history")) {
                string = horizontalHashTagListViewHolder.itemView.getResources().getString(R.string.__res_0x7f1171fa);
            } else {
                string = "";
            }
            Intrinsics.checkNotNull(string);
            String challengeName2 = hashTagItem.LIZ.getChallengeName();
            View view = horizontalHashTagListViewHolder.itemView;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(challengeName2);
            sb2.append(',');
            sb2.append(string);
            sb2.append(',');
            sb2.append(string2);
            view.setContentDescription(StringBuilderCache.release(sb2));
            View itemView = horizontalHashTagListViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            int iDip2Px = (int) UIUtils.dip2Px(12.0f);
            itemView.setPadding(iDip2Px, 0, iDip2Px, 0);
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            if ((layoutParams instanceof RecyclerView.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = (int) UIUtils.dip2Px(36.0f);
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams2);
            itemView.setBackgroundResource(R.drawable.__res_0x7f080cca);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(horizontalHashTagListViewHolder.itemView, new ACListenerS31S0200000_18(horizontalHashTagListViewHolder, hashTagItem, 7));
            HashTagMobHelper hashTagMobHelper = (HashTagMobHelper) horizontalHashTagListViewHolder.e.getValue();
            if (hashTagMobHelper != null) {
                hashTagMobHelper.el1(hashTagItem, Integer.valueOf(horizontalHashTagListViewHolder.getAdapterPosition()), horizontalHashTagListViewHolder.c, Integer.valueOf(horizontalHashTagListViewHolder.b));
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C0U35)) {
            return;
        }
        Object obj2 = this.f3277m.get(i);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        Collection mItems = this.f3277m;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        viewHolder.getClass();
        obj2.getClass();
    }

    public HorizontalHashTagListAdapter(InterfaceC766420TvB interfaceC766420TvB, Function2 onItemClick, EditReportModel editReportModel, String str, InterfaceC766410TvA interfaceC766410TvA) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.o = interfaceC766420TvB;
        this.p = onItemClick;
        this.q = 1;
        this.r = editReportModel;
        this.s = str;
        setShowFooter(false);
    }

    public static final class HorizontalHashTagListViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int f = 0;
        public final Function2<Integer, AVChallenge, Unit> a;
        public final int b;
        public final EditReportModel c;
        public final String d;
        public final Lazy e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HorizontalHashTagListViewHolder(ViewGroup parent, View itemView, Function2<? super Integer, ? super AVChallenge, Unit> onItemClick, int i, EditReportModel editReportModel, String str) {
            super(itemView);
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
            this.a = onItemClick;
            this.b = i;
            this.c = editReportModel;
            this.d = str;
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS543S0200000_18(itemView, parent, 96));
        }
    }
}
