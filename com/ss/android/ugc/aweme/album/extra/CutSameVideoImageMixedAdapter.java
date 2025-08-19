package com.ss.android.ugc.aweme.album.extra;

import X.C02ZB;
import X.C0RK7;
import X.C1501905na;
import X.C1775860wCj;
import X.C676810QZw;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class CutSameVideoImageMixedAdapter extends VideoImageMixedBaseAdapter {
    public final String g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(74));
    public int i = -1;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList<CutSameVideoImageExtraData> f8563m = new ArrayList<>();

    public final boolean LLLLZIL() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    public final void LLLLZLLIL() {
        int i = this.i;
        if (i >= 0 && i < getItemCount()) {
            notifyItemChanged(this.i);
        }
    }

    public static MyMediaModel LLLLZI() {
        MyMediaModel myMediaModel = new MyMediaModel(System.currentTimeMillis());
        myMediaModel.setFileLocalUriPath("");
        myMediaModel.setThumbnail("");
        myMediaModel.setDuration(0L);
        myMediaModel.setType(4);
        return myMediaModel;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public CutSameVideoImageExtraData LLLLLLL() {
        int iLLLLLLJ = LLLLLLJ();
        if (iLLLLLLJ >= 0 && iLLLLLLJ < this.f8563m.size()) {
            return this.f8563m.get(iLLLLLLJ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public int LLLLLLJ() {
        Iterator<MyMediaModel> it = this.e.iterator();
        int i = 0;
        while (it.hasNext()) {
            MyMediaModel next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (VideoImageMixedBaseAdapter.LLLLLLLLLL(next)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public void LLLLLLLZIL(ArrayList<CutSameVideoImageExtraData> arrayList) {
        if (C676810QZw.LIZ(arrayList)) {
            return;
        }
        Intrinsics.checkNotNull(arrayList);
        this.f8563m = arrayList;
    }

    public CutSameVideoImageMixedAdapter(String str) {
        this.g = str;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLLJLJLL(int i) {
        int i2 = 1;
        if (1 <= i) {
            while (true) {
                this.e.add(LLLLZI());
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.i = LLLLLLJ();
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLLLZ(ArrayList<MyMediaModel> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        super.LLLLLLZ(mediaList);
        this.i = LLLLLLJ();
        LLLLZLLIL();
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final Integer LLLLLLZZ(MyMediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        int iIndexOf = this.e.indexOf(mediaModel);
        if (iIndexOf > -1 && iIndexOf < getItemCount()) {
            return Integer.valueOf(iIndexOf);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public void LLLLIL(MyMediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        int iLLLLLLJ = LLLLLLJ();
        if (iLLLLLLJ >= 0 && iLLLLLLJ < getItemCount()) {
            this.e.remove(iLLLLLLJ);
            this.e.add(iLLLLLLJ, mediaModel);
            notifyItemChanged(iLLLLLLJ);
            this.i = LLLLLLJ();
            LLLLZLLIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final boolean LLLLLJIL(MyMediaModel myMediaModel) {
        long duration;
        if (myMediaModel != null && !myMediaModel.isVideoType()) {
            return true;
        }
        CutSameVideoImageExtraData cutSameVideoImageExtraDataLLLLLLL = LLLLLLL();
        if (cutSameVideoImageExtraDataLLLLLLL != null && !cutSameVideoImageExtraDataLLLLLLL.d) {
            return false;
        }
        long j = 0;
        if (myMediaModel != null) {
            duration = myMediaModel.getDuration();
        } else {
            duration = 0;
        }
        CutSameVideoImageExtraData cutSameVideoImageExtraDataLLLLLLL2 = LLLLLLL();
        if (cutSameVideoImageExtraDataLLLLLLL2 != null) {
            j = cutSameVideoImageExtraDataLLLLLLL2.a;
        }
        if (duration >= j) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final boolean LLLLLILLIL(MyMediaModel myMediaModel) {
        CutSameVideoImageExtraData cutSameVideoImageExtraDataLLLLLLL;
        String str;
        if (myMediaModel == null || !CusameLoopFillingSlotTemplate.LIZ(this.g) || (cutSameVideoImageExtraDataLLLLLLL = LLLLLLL()) == null || (str = cutSameVideoImageExtraDataLLLLLLL.b) == null || str.length() == 0) {
            return true;
        }
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("algorithm:");
        sb.append(str);
        sb.append(", mediaModel.type=");
        sb.append(myMediaModel.getType());
        sb.append(", path = ");
        sb.append(myMediaModel.getFileLocalUriPath());
        ToolsLogUtil.d(c0rk7, "CutSameVideoImageAdapter", StringBuilderCache.release(sb));
        if (myMediaModel.getType() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public void LLLLLL(MyMediaModel myMediaModel) {
        if (myMediaModel == null) {
            return;
        }
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(this.e.get(i).getFileLocalUriPath(), myMediaModel.getFileLocalUriPath()) && TextUtils.equals(this.e.get(i).LIZIZ(), myMediaModel.LIZIZ())) {
                if (i >= 0) {
                    int iLLLLLLJ = LLLLLLJ();
                    if (iLLLLLLJ == -1) {
                        this.i = i;
                    } else if (iLLLLLLJ >= i) {
                        LLLLZLLIL();
                        this.i = i;
                    }
                    this.e.remove(myMediaModel);
                    this.e.add(i, LLLLZI());
                    notifyItemChanged(i);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLL(boolean z, boolean z2) {
        this.j = z;
        this.l = z2;
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new CutSameVideoImageMixedViewHolder(this, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LJJLIIIJJI(RecyclerView.ViewHolder sourceHolder, RecyclerView.ViewHolder targetHolder) {
        Intrinsics.checkNotNullParameter(sourceHolder, "sourceHolder");
        Intrinsics.checkNotNullParameter(targetHolder, "targetHolder");
        int adapterPosition = sourceHolder.getAdapterPosition();
        int adapterPosition2 = targetHolder.getAdapterPosition();
        if (adapterPosition < this.e.size() && adapterPosition2 < this.e.size()) {
            notifyItemMoved(adapterPosition, adapterPosition2);
            MyMediaModel myMediaModelRemove = this.e.remove(adapterPosition);
            Intrinsics.checkNotNullExpressionValue(myMediaModelRemove, "removeAt(...)");
            this.e.add(adapterPosition2, myMediaModelRemove);
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public final void LLLLJI(MyMediaModel mediaModel, int i) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        if (i >= 0 && i < getItemCount()) {
            this.e.remove(i);
            this.e.add(i, mediaModel);
            notifyItemChanged(i);
            this.i = LLLLLLJ();
            LLLLZLLIL();
        }
    }

    public final void LLLLZ(SmartImageView smartImageView, int i) {
        if (LLLLZIL()) {
            LLLLLZL(smartImageView, TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), i);
        } else {
            LLLLLZL(smartImageView, TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), i);
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        CutSameVideoImageMixedViewHolder cutSameVideoImageMixedViewHolder = (CutSameVideoImageMixedViewHolder) holder;
        cutSameVideoImageMixedViewHolder.l2(this.e.get(i), cutSameVideoImageMixedViewHolder, i);
        if (this.d) {
            TextView textView = cutSameVideoImageMixedViewHolder.b;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f061be9));
        }
    }

    public class CutSameVideoImageMixedViewHolder extends VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder {
        public final Lazy q;
        public final Lazy r;
        public final /* synthetic */ CutSameVideoImageMixedAdapter s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CutSameVideoImageMixedViewHolder(CutSameVideoImageMixedAdapter cutSameVideoImageMixedAdapter, ViewGroup parent) {
            super(cutSameVideoImageMixedAdapter, parent);
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.s = cutSameVideoImageMixedAdapter;
            this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(cutSameVideoImageMixedAdapter, parent, 23));
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(cutSameVideoImageMixedAdapter, parent, 22));
            this.r = lazy;
            Context context = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float fDip2Px = UIUtils.dip2Px(context, 1.0f);
            if (cutSameVideoImageMixedAdapter.j) {
                if (!cutSameVideoImageMixedAdapter.f8563m.isEmpty()) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(13);
                    this.b.setTextColor(((Number) lazy.getValue()).intValue());
                    this.b.setShadowLayer(fDip2Px, 0.0f, 0.0f, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
                    TextView textView = this.b;
                    textView.setPadding(C1501905na.LIZ(8.0f), textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
                }
                this.g.setBackgroundResource(R.drawable.__res_0x7f080c41);
                StyleImageView styleImageView = this.e;
                if (styleImageView != null) {
                    styleImageView.setBackgroundResource(R.drawable.__res_0x7f080c3e);
                }
            }
            if (cutSameVideoImageMixedAdapter.LLLLZIL()) {
                this.g.setBackgroundResource(R.drawable.__res_0x7f080511);
                StyleImageView styleImageView2 = this.e;
                if (styleImageView2 != null) {
                    styleImageView2.setBackgroundResource(R.drawable.__res_0x7f080c3d);
                }
            }
            cutSameVideoImageMixedAdapter.LLLLZ(this.a, 0);
        }

        public void l2(MyMediaModel myMediaModel, CutSameVideoImageMixedViewHolder holder, int i) {
            long j;
            int i2;
            ArrayList<CutSameVideoImageExtraData> arrayList;
            int i3;
            Intrinsics.checkNotNullParameter(holder, "holder");
            h2(i, myMediaModel, holder);
            this.s.getClass();
            if (VideoImageMixedBaseAdapter.LLLLLLLLLL(myMediaModel)) {
                this.f.setVisibility(8);
                View view = this.g;
                if (i == this.s.i) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view.setVisibility(i2);
                TextView textView = this.d;
                if (textView != null) {
                    if (this.s.l) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    textView.setVisibility(i3);
                }
                this.b.setTextColor(((Number) this.q.getValue()).intValue());
                CutSameVideoImageMixedAdapter cutSameVideoImageMixedAdapter = this.s;
                if (cutSameVideoImageMixedAdapter.j && ((arrayList = cutSameVideoImageMixedAdapter.f8563m) == null || arrayList.isEmpty())) {
                    this.b.setVisibility(8);
                } else {
                    this.b.setVisibility(0);
                }
            } else {
                this.f.setVisibility(0);
                this.g.setVisibility(8);
                this.b.setTextColor(((Number) this.r.getValue()).intValue());
                TextView textView2 = this.d;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                if (this.s.j) {
                    this.b.setVisibility(8);
                } else {
                    this.b.setVisibility(0);
                }
            }
            CutSameVideoImageMixedAdapter cutSameVideoImageMixedAdapter2 = this.s;
            if (!C676810QZw.LIZ(cutSameVideoImageMixedAdapter2.f8563m) && i >= 0 && i < cutSameVideoImageMixedAdapter2.f8563m.size()) {
                j = cutSameVideoImageMixedAdapter2.f8563m.get(i).a;
            } else {
                j = 0;
            }
            TextView textView3 = this.b;
            textView3.setText(textView3.getContext().getResources().getString(R.string.__res_0x7f116100, Float.valueOf((j * 1.0f) / 1000.0f)));
        }
    }

    public void LLLLZLL(int i, int i2) {
        int iIndexOf;
        int i3 = this.i;
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.e, i3);
        ArrayList<MyMediaModel> list = this.e;
        AFLambdaS429S0000000_16 getKeptInfo = AFLambdaS429S0000000_16.get$arr$(0);
        ALambdaS953S0100000_16 aLambdaS953S0100000_16 = new ALambdaS953S0100000_16(this, 11);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(getKeptInfo, "getKeptInfo");
        int size = list.size();
        if (i >= 0 && i < size && i2 >= 0 && i2 < size) {
            Pair<Integer, Integer> pairLIZIZ = C02ZB.LIZIZ(i, i2);
            int iIntValue = pairLIZIZ.getFirst().intValue();
            int iIntValue2 = pairLIZIZ.getSecond().intValue();
            ArrayList arrayList = new ArrayList();
            if (iIntValue <= iIntValue2) {
                int i4 = iIntValue;
                while (true) {
                    arrayList.add(getKeptInfo.invoke(list.get(i4), Integer.valueOf(i4)));
                    if (i4 == iIntValue2) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            list.add(i2, list.remove(i));
            if (iIntValue <= iIntValue2) {
                int i5 = iIntValue;
                while (true) {
                    aLambdaS953S0100000_16.invoke(list.get(i5), arrayList.get(i5 - iIntValue));
                    if (i5 == iIntValue2) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        if (orNull != null && (iIndexOf = this.e.indexOf(orNull)) != i3) {
            this.i = iIndexOf;
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        onBindViewHolder(holder, i);
    }

    public static void LLLLLZL(SmartImageView smartImageView, float f, int i) {
        if (smartImageView != null) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(f);
            builderNewBuilder.LIZJ = i;
            Context context = smartImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            builderNewBuilder.LIZIZ = UIUtils.dip2Px(context, 1.0f);
            smartImageView.setCircleOptions(builderNewBuilder.build());
        }
    }

    @Override // com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter
    public void LLLLLIL(int i, MyMediaModel mediaModel, VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder holder) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(FileAdapterUtils.LJII(mediaModel.getFileLocalUriPath()));
        lightenImageRequestBuilderLIZJ.into(holder.a);
        lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.RGB_565);
        lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
        if (this.k) {
            i2 = R.drawable.__res_0x7f0825f1;
        } else if (this.d) {
            i2 = R.drawable.__res_0x7f0848c0;
        } else if (LLLLZIL() && this.j) {
            i2 = R.drawable.__res_0x7f0848bf;
        } else if (this.j) {
            i2 = R.drawable.__res_0x7f0848c1;
        } else {
            i2 = R.drawable.__res_0x7f0848be;
        }
        lightenImageRequestBuilderLIZJ.placeholder(i2);
        lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.RGB_565);
        lightenImageRequestBuilderLIZJ.resize(i, i);
        lightenImageRequestBuilderLIZJ.transform(new C1775860wCj(null));
        lightenImageRequestBuilderLIZJ.display();
    }
}
