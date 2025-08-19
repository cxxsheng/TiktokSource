package com.ss.android.ugc.aweme.face2face.ui;

import X.C1361120lPn;
import X.C1361130lPo;
import X.C1361140lPp;
import X.C1361220lPx;
import X.C1361470lQM;
import X.C1361490lQO;
import X.C1361530lQS;
import X.C2226908hE;
import X.C2291591Eg6;
import X.C358901Ku;
import X.InterfaceC1361150lPq;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.face2face.viewholder.F2fGameItemViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fNearbyObjectAdapter extends BaseAdapter<Aweme> {
    public final Lazy A;
    public final Lazy B;
    public final int C;
    public final int D;
    public boolean E;
    public final C1361140lPp F;
    public View G;
    public View H;
    public final Lazy I;
    public final Context x;
    public List<C1361530lQS> y;
    public final List<C1361490lQO> z;

    public final int LLLLZIL() {
        if (this.H != null) {
            return 1;
        }
        return 0;
    }

    public final int LLLLZLL() {
        if (this.G != null) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.y.size() + ((ArrayList) this.z).size() + LLLLZLL() + LLLLZIL();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        super.onBindFooterViewHolder(viewHolder);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.itemView.clearAnimation();
        C2291591Eg6.LIZ(holder.itemView);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < 1 && this.G != null) {
            return -3;
        }
        if (i < this.y.size() + LLLLZLL()) {
            return 0;
        }
        if (i < this.y.size() + LLLLZLL() + LLLLZIL() && LLLLZIL() > 0) {
            return -7;
        }
        if (i < this.y.size() + ((ArrayList) this.z).size() + LLLLZIL() + LLLLZLL()) {
            return -6;
        }
        if (i < getBasicItemCount()) {
            C1361530lQS c1361530lQS = (C1361530lQS) CollectionsKt___CollectionsKt.getOrNull(this.y, i - LLLLZLL());
            if (c1361530lQS != null) {
                return c1361530lQS.LIZJ();
            }
            return -100;
        }
        return super.getItemViewType(i);
    }

    public F2fNearbyObjectAdapter(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = context;
        this.y = new ArrayList();
        this.z = new ArrayList();
        C358901Ku.LIZ();
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 272));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 270));
        this.C = UnitUtils.dp2px(72);
        this.D = UnitUtils.dp2px(12);
        C1361140lPp c1361140lPpLIZ = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            c1361140lPpLIZ = C1361130lPo.LIZ(fragmentActivity);
        }
        this.F = c1361140lPpLIZ;
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 271));
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060097);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060097);
        this.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.0lQN
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                if (this.LIZ.getItemViewType(i) == -6) {
                    return 3;
                }
                return 6;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        final View view;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (i != -7) {
            if (i != -6) {
                if (i != -3) {
                    if (i != -2) {
                        if (i != 0) {
                            if (i != 1) {
                                view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1319, viewGroup, false);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.MarginLayoutParams(-1, this.C));
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                int i2 = this.D;
                                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i2, 0, i2, 0);
                                Intrinsics.checkNotNull(view);
                            } else {
                                Context context = viewGroup.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                view = new C1361220lPx(context);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.MarginLayoutParams(-1, -2));
                                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                int i3 = this.D;
                                ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(i3, 0, i3, 0);
                            }
                        } else {
                            Context context2 = viewGroup.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            view = new F2NearByMixItemView(context2, null);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.MarginLayoutParams(-1, -2));
                            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            int i4 = this.D;
                            ((ViewGroup.MarginLayoutParams) layoutParams3).setMargins(i4, 0, i4, 0);
                        }
                    } else {
                        Context context3 = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        view = new F2fGroupCreateItemView(context3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.MarginLayoutParams(-1, -2));
                        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        int i5 = this.D;
                        ((ViewGroup.MarginLayoutParams) layoutParams4).setMargins(i5, 0, i5, 0);
                        ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS502S0200000_29(viewGroup, this, 31));
                    }
                } else {
                    view = this.G;
                    if (view == null) {
                        view = new View(viewGroup.getContext());
                    }
                }
            } else {
                Context context4 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                return new F2fGameItemViewHolder(new F2fGameItemView(context4));
            }
        } else {
            view = this.H;
            if (view == null) {
                view = new View(viewGroup.getContext());
            }
        }
        return new RecyclerView.ViewHolder(view) { // from class: X.0lQP
        };
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        F2fGameItemViewHolder f2fGameItemViewHolder;
        RoundCornerFrameLayout roundCornerFrameLayout;
        F2NearByMixItemView f2NearByMixItemView;
        int iIntValue;
        int iLIZJ;
        C1361120lPn c1361120lPn;
        View view;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C1361220lPx c1361220lPx;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != -6) {
            int iIntValue2 = 0;
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    View view2 = viewHolder.itemView;
                    if ((view2 instanceof C1361220lPx) && (c1361220lPx = (C1361220lPx) view2) != null) {
                        C1361530lQS c1361530lQS = (C1361530lQS) CollectionsKt___CollectionsKt.getOrNull(this.y, i - LLLLZLL());
                        C1361140lPp c1361140lPp = this.F;
                        if (c1361140lPp != null && (mutableLiveData2 = c1361140lPp.d) != null && (value2 = mutableLiveData2.getValue()) != null) {
                            iIntValue2 = value2.intValue();
                        }
                        c1361220lPx.LIZIZ(c1361530lQS, iIntValue2);
                    }
                }
            } else {
                View view3 = viewHolder.itemView;
                if ((view3 instanceof F2NearByMixItemView) && (f2NearByMixItemView = (F2NearByMixItemView) view3) != null) {
                    C1361530lQS c1361530lQS2 = (C1361530lQS) CollectionsKt___CollectionsKt.getOrNull(this.y, i - LLLLZLL());
                    C1361140lPp c1361140lPp2 = this.F;
                    if (c1361140lPp2 != null && (mutableLiveData = c1361140lPp2.d) != null && (value = mutableLiveData.getValue()) != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (c1361530lQS2 != null) {
                        iLIZJ = c1361530lQS2.LIZJ();
                    } else {
                        iLIZJ = -1;
                    }
                    for (Map.Entry<Integer, InterfaceC1361150lPq> entry : f2NearByMixItemView.e.entrySet()) {
                        Object value3 = entry.getValue();
                        if (value3 instanceof View) {
                            view = (View) value3;
                        } else {
                            view = null;
                        }
                        if (entry.getKey().intValue() != iLIZJ) {
                            if (view != null) {
                                view.setVisibility(8);
                            }
                        } else if (view != null) {
                            view.setVisibility(0);
                        }
                    }
                    InterfaceC1361150lPq interfaceC1361150lPq = f2NearByMixItemView.e.get(Integer.valueOf(iLIZJ));
                    if (interfaceC1361150lPq != null) {
                        interfaceC1361150lPq.LIZIZ(c1361530lQS2, iIntValue);
                    }
                    if (c1361530lQS2 != null && c1361530lQS2.LIZJ() == -10 && (c1361120lPn = (C1361120lPn) this.I.getValue()) != null) {
                        f2NearByMixItemView.d.LIZJ(c1361120lPn);
                    }
                }
            }
        } else if ((viewHolder instanceof F2fGameItemViewHolder) && (f2fGameItemViewHolder = (F2fGameItemViewHolder) viewHolder) != null) {
            C1361490lQO c1361490lQO = (C1361490lQO) ((ArrayList) this.z).get((i - (LLLLZLL() + this.y.size())) - LLLLZIL());
            f2fGameItemViewHolder.b = c1361490lQO;
            if (c1361490lQO != null) {
                Effect effect = c1361490lQO.LIZ;
                if (effect != null) {
                    f2fGameItemViewHolder.a.setCorner(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    F2fGameItemView f2fGameItemView = f2fGameItemViewHolder.a;
                    f2fGameItemView.getClass();
                    f2fGameItemView.f = effect;
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(effect.getIcon_url().getUri(), effect.getIcon_url().getUrl_list()));
                    lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(f2fGameItemViewHolder.itemView, R.id.cover));
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad.display();
                    ((TextView) f2fGameItemViewHolder.a.LIZJ(R.id.tv_title)).setText(effect.getName());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "face_to_face");
                    eventMapBuilderNewBuilder.appendParam("game_name", effect.getName());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("douyidou_game_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.viewholder.F2fGameItemViewHolder", "com.ss.android.ugc.aweme.face2face.viewholder.F2fGameItemViewHolder", "bindEffect", "(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)V", "0");
                } else {
                    f2fGameItemViewHolder.a.setCorner(0.0f);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) c1361490lQO.LIZIZ);
                    lightenImageRequestBuilderLoad2.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(f2fGameItemViewHolder.itemView, R.id.cover));
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad2.display();
                    ((TextView) f2fGameItemViewHolder.a.LIZJ(R.id.tv_title)).setText(c1361490lQO.LIZJ);
                    TrackerAttributionWrapper.LIZLLL("douyidou_multiplayer_game_show", "com.ss.android.ugc.aweme.face2face.viewholder.F2fGameItemViewHolder", "com.ss.android.ugc.aweme.face2face.viewholder.F2fGameItemViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/face2face/bean/F2fGameItemBean;)V", "0");
                }
            }
        }
        View view4 = viewHolder.itemView;
        if ((view4 instanceof RoundCornerFrameLayout) && (roundCornerFrameLayout = (RoundCornerFrameLayout) view4) != null) {
            if (i == LLLLZLL()) {
                if (this.y.size() == 1) {
                    roundCornerFrameLayout.setRadius(C1361470lQM.LIZLLL);
                    return;
                } else {
                    roundCornerFrameLayout.setRadius(C1361470lQM.LIZIZ);
                    return;
                }
            }
            if (i == (LLLLZLL() + this.y.size()) - 1) {
                roundCornerFrameLayout.setRadius(C1361470lQM.LIZJ);
            } else {
                roundCornerFrameLayout.setRadius(C1361470lQM.LJ);
            }
        }
    }
}
