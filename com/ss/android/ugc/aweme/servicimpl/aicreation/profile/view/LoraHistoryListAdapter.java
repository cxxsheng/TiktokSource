package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view;

import X.C0GP7;
import X.C418980GOf;
import X.C419770GRg;
import X.C419780GRh;
import X.C676260QXt;
import X.C677850Qbc;
import X.C706770RhA;
import Y.ASListenerS4S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitReqSource;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.ItemSelectStatus;
import com.ss.android.ugc.aweme.setting.AiPortraitSettings;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.vivo.push.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class LoraHistoryListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Activity a;
    public final CoroutineScope b;
    public final Function1<List<AigcGenerationStruct>, Deferred<Boolean>> c;
    public final Function0<RecyclerView> d;
    public final Function0<AiPortraitModelListResponse> e;
    public final Function0<AiProfileModelResponse> f;
    public final int g;
    public final List<C0GP7<AigcGenerationStruct>> h;
    public final List<C0GP7<AigcGenerationStruct>> i;
    public Function0<Unit> j;
    public Function0<Boolean> k;
    public Function0<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Integer, Unit> f12265m;
    public final SimpleDateFormat n;
    public final SimpleDateFormat o;
    public Pair<Boolean, Integer> p;
    public boolean q;
    public Set<String> r;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.h).size() + 1;
    }

    public final List<AigcGenerationStruct> LLLLLJIL() {
        List<C0GP7<AigcGenerationStruct>> list = this.i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<C0GP7<AigcGenerationStruct>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZJ);
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.q && i == ((ArrayList) this.h).size()) {
            return 2;
        }
        if (i == ((ArrayList) this.h).size()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new ASListenerS4S0100000_9(this, 2));
    }

    public static boolean LLLLLL(AigcGenerationStruct aigcGenerationStruct) {
        if (aigcGenerationStruct.getIsMultiPortraitImpl()) {
            Integer multiPortraitReqSourceImpl = aigcGenerationStruct.getMultiPortraitReqSourceImpl();
            int value = AiPortraitReqSource.AiPortraitReqSourceIMGroup.getValue();
            if (multiPortraitReqSourceImpl == null || multiPortraitReqSourceImpl.intValue() != value) {
                Integer multiPortraitReqSourceImpl2 = aigcGenerationStruct.getMultiPortraitReqSourceImpl();
                int value2 = AiPortraitReqSource.AiPortraitReqSourceIMExternalShare.getValue();
                if (multiPortraitReqSourceImpl2 != null && multiPortraitReqSourceImpl2.intValue() == value2) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LLLLLJLJLL(AigcGenerationStruct aigcGenerationStruct) {
        Activity activity = this.a;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = this.a.getString(R.string.__res_0x7f1104a6);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
        BuildersKt__Builders_commonKt.launch$default(this.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LoraHistoryListAdapter$handleFailedTaskOld$1(this, aigcGenerationStruct, null), 2, null);
    }

    public final void setData(List<C0GP7<AigcGenerationStruct>> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        ((ArrayList) this.h).clear();
        ((ArrayList) this.h).addAll(newList);
        this.p = TuplesKt.to(Boolean.FALSE, this.p.getSecond());
        notifyDataSetChanged();
    }

    public static void LLLLIL(C419770GRg c419770GRg) {
        boolean z;
        if (AiPortraitSettings.getSettings().getRecordListDefaultCover().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f080389);
            lightenImageRequestBuilderLoad.callerId("AIPortraitProfileActivity");
            lightenImageRequestBuilderLoad.with(c419770GRg.a.getContext());
            lightenImageRequestBuilderLoad.LJII = true;
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
            lightenImageRequestBuilderLoad.into(c419770GRg.a);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(AiPortraitSettings.getSettings().getRecordListDefaultCover());
        lightenImageRequestBuilderLoad2.with(c419770GRg.a.getContext());
        lightenImageRequestBuilderLoad2.callerId("AIPortraitProfileActivity");
        lightenImageRequestBuilderLoad2.LJII = true;
        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad2.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad2.into(c419770GRg.a);
        lightenImageRequestBuilderLoad2.display();
    }

    public final void LLLLJI(RecyclerView.ViewHolder viewHolder) {
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.p.getSecond().intValue();
        layoutParams2.setFullSpan(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, layoutParams);
        if (this.l.invoke().booleanValue() && NetworkUtils.isNetworkAvailableFast(this.a)) {
            viewHolder.itemView.setVisibility(4);
        } else {
            if (!this.p.getFirst().booleanValue()) {
                viewHolder.itemView.setVisibility(4);
                final RecyclerView recyclerViewInvoke = this.d.invoke();
                TimonTransmit.android_view_View_post(recyclerViewInvoke, new Runnable() { // from class: X.0GRm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LLLLLLJ(recyclerViewInvoke);
                    }
                });
                return;
            }
            viewHolder.itemView.setVisibility(0);
        }
    }

    public final void LLLLLLJ(RecyclerView recyclerView) {
        boolean z;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
        boolean z2 = true;
        View viewFindViewByPosition = layoutManager.findViewByPosition(((ArrayList) this.h).size() - 1);
        if (viewFindViewByPosition != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int height = viewFindViewByPosition.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            View viewFindViewByPosition2 = layoutManager.findViewByPosition(((ArrayList) this.h).size());
            if (viewFindViewByPosition2 != null) {
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((recyclerView.getHeight() - viewFindViewByPosition2.getHeight()) - (height * (((((ArrayList) this.h).size() - 1) / 3) + 1)), 0);
                if (iCoerceAtLeast != this.p.getSecond().intValue()) {
                    z = true;
                } else {
                    z = false;
                }
                this.p = TuplesKt.to(Boolean.TRUE, Integer.valueOf(iCoerceAtLeast));
                viewFindViewByPosition2.setVisibility(0);
                ViewGroup.LayoutParams layoutParams2 = viewFindViewByPosition2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.p.getSecond().intValue();
                if (z) {
                    viewFindViewByPosition2.requestLayout();
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        View viewFindViewByPosition3 = layoutManager.findViewByPosition(((ArrayList) this.h).size());
        if (viewFindViewByPosition3 != null) {
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(recyclerView.getHeight() - viewFindViewByPosition3.getHeight(), 0), 0);
            if (iCoerceAtLeast2 == this.p.getSecond().intValue()) {
                z2 = false;
            }
            this.p = TuplesKt.to(Boolean.TRUE, Integer.valueOf(iCoerceAtLeast2));
            viewFindViewByPosition3.setVisibility(0);
            ViewGroup.LayoutParams layoutParams3 = viewFindViewByPosition3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = this.p.getSecond().intValue();
            if (z2) {
                viewFindViewByPosition3.requestLayout();
            }
        }
    }

    public final void LLLLL(C419770GRg c419770GRg, C0GP7<AigcGenerationStruct> c0gp7) {
        Map<String, List<AigcResource>> resourceMapImpl = c0gp7.LIZJ.getResourceMapImpl();
        if (resourceMapImpl != null && resourceMapImpl.containsKey(AIGCResourceMapKey.LIVE_PHOTOS.getValue()) && c0gp7.LIZ == ItemSelectStatus.IDLE) {
            AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
            if (AILivePhotoEditToolbarExperiment.LIZIZ() && !this.q) {
                c419770GRg.c.setVisibility(0);
                return;
            }
        }
        c419770GRg.c.setVisibility(8);
    }

    public final void LLLLLILLIL(C419770GRg c419770GRg, C0GP7<AigcGenerationStruct> c0gp7) {
        if (this.q && c0gp7.LIZ == ItemSelectStatus.IDLE) {
            Integer taskStatusImpl = c0gp7.LIZJ.getTaskStatusImpl();
            int value = AiGenerationTaskStatusEnum.AiGenerationTaskStatusFinished.getValue();
            if (taskStatusImpl != null && taskStatusImpl.intValue() == value) {
                Map<String, List<AigcResource>> resourceMapImpl = c0gp7.LIZJ.getResourceMapImpl();
                if (resourceMapImpl != null) {
                    if (resourceMapImpl.containsKey(AIGCResourceMapKey.VIDEOS.getValue())) {
                        c419770GRg.i.setImageResource(R.drawable.__res_0x7f080364);
                        c419770GRg.i.setVisibility(0);
                        return;
                    } else if (resourceMapImpl.containsKey(AIGCResourceMapKey.LIVE_PHOTOS.getValue())) {
                        c419770GRg.i.setImageResource(R.drawable.__res_0x7f080363);
                        c419770GRg.i.setVisibility(0);
                        return;
                    } else {
                        c419770GRg.i.setVisibility(8);
                        return;
                    }
                }
                return;
            }
        }
        c419770GRg.i.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1da4, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C419770GRg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.q);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d9f, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0GRl
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._6);
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1da5, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.0GRh
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id._2_res_0x7f0a0697);
                textView.setText(new SpannableStringBuilder().append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getContext().getString(R.string.__res_0x7f1104b0), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0624df)), 33).append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getContext().getString(R.string.__res_0x7f1103e6), new ClickableSpan() { // from class: X.0GTW
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        C2268221DjV.LIZ().LJI().LIZLLL(AiPortraitSettings.getSettings().getAiProfilePortraitArchivesLegalNotice(), null);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getContext();
                        if (context != null) {
                            super.updateDrawState(ds);
                            ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0602f4));
                            ds.setUnderlineText(false);
                        }
                    }
                }, 33));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                ViewCompat.enableAccessibleClickableSpanSupport(textView);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LLLLLIL(C419770GRg c419770GRg, C0GP7 c0gp7) {
        int i = C418980GOf.LIZ[c0gp7.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c419770GRg.b.setVisibility(0);
                return;
            }
        }
        Integer taskStatusImpl = ((AigcGenerationStruct) c0gp7.LIZJ).getTaskStatusImpl();
        int value = AiGenerationTaskStatusEnum.AiGenerationTaskStatusFinished.getValue();
        if (taskStatusImpl != null && taskStatusImpl.intValue() == value) {
            c419770GRg.b.setVisibility(8);
            return;
        }
        int value2 = AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue();
        if (taskStatusImpl == null || taskStatusImpl.intValue() != value2) {
            int value3 = AiGenerationTaskStatusEnum.AiGenerationTaskStatusFailed.getValue();
            if (taskStatusImpl == null || taskStatusImpl.intValue() != value3) {
                int value4 = AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue();
                if (taskStatusImpl == null || taskStatusImpl.intValue() != value4) {
                    int value5 = AiGenerationTaskStatusEnum.AiMultiPortraitTaskStatusInitiated.getValue();
                    if (taskStatusImpl == null || taskStatusImpl.intValue() != value5) {
                        int value6 = AiGenerationTaskStatusEnum.AiMultiPortraitTaskStatusExpired.getValue();
                        if (taskStatusImpl == null || taskStatusImpl.intValue() != value6) {
                            return;
                        }
                    }
                }
            }
        }
        c419770GRg.b.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0141  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
        /*
            Method dump skipped, instructions count: 1195
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), "select")) {
                if (holder instanceof C419780GRh) {
                    LLLLJI(holder);
                } else if (holder instanceof C419770GRg) {
                    C0GP7<AigcGenerationStruct> c0gp7 = (C0GP7) ((ArrayList) this.h).get(i);
                    C419770GRg c419770GRg = (C419770GRg) holder;
                    LLLLLIL(c419770GRg, c0gp7);
                    int i2 = C418980GOf.LIZ[c0gp7.LIZ.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                c419770GRg.i.setVisibility(8);
                                c419770GRg.c.setVisibility(8);
                                c419770GRg.h.setVisibility(0);
                                c419770GRg.h.setImageResource(R.drawable.__res_0x7f08038e);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            c419770GRg.i.setVisibility(8);
                            c419770GRg.c.setVisibility(8);
                            c419770GRg.h.setVisibility(0);
                            c419770GRg.h.setImageResource(R.drawable.__res_0x7f08038d);
                        }
                    } else {
                        LLLLL(c419770GRg, c0gp7);
                        LLLLLILLIL(c419770GRg, c0gp7);
                        c419770GRg.h.setVisibility(8);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public LoraHistoryListAdapter(Activity context, LifecycleCoroutineScope coroutineScope, Function1 deleteLoraRecordList, Function0 recyclerViewProvider, Function0 aiModelListProvider, Function0 aiSingleModelProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(deleteLoraRecordList, "deleteLoraRecordList");
        Intrinsics.checkNotNullParameter(recyclerViewProvider, "recyclerViewProvider");
        Intrinsics.checkNotNullParameter(aiModelListProvider, "aiModelListProvider");
        Intrinsics.checkNotNullParameter(aiSingleModelProvider, "aiSingleModelProvider");
        this.a = context;
        this.b = coroutineScope;
        this.c = deleteLoraRecordList;
        this.d = recyclerViewProvider;
        this.e = aiModelListProvider;
        this.f = aiSingleModelProvider;
        this.g = (C706770RhA.LJIIIZ(context) - (((int) UIUtils.dip2Px(context, 16.0f)) * 3)) / 3;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = AFLambdaS305S0000000_9.get$arr$(506);
        this.k = AFLambdaS305S0000000_9.get$arr$(505);
        this.l = AFLambdaS305S0000000_9.get$arr$(BuildConfig.VERSION_CODE);
        this.f12265m = AFLambdaS362S0000000_9.get$arr$(238);
        this.n = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
        this.o = new SimpleDateFormat("MM-dd", Locale.CHINA);
        this.p = TuplesKt.to(Boolean.FALSE, 0);
        this.r = new LinkedHashSet();
    }
}
