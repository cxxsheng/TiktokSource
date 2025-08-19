package com.ss.android.ugc.aweme.socialnotice.view.adapter;

import X.C08CP;
import X.C0B0K;
import X.C158T;
import X.C159C;
import X.C159V;
import X.C1830150xcI;
import X.C1853050yDE;
import X.C19471010zp;
import X.C194817113s;
import X.C194880116d;
import X.C205160159n;
import X.C2240521Cfv;
import X.C2240641Cg7;
import X.C2240691CgC;
import X.C2240821CgP;
import X.C2241141Cgv;
import X.C2241281Ch9;
import X.C2241431ChO;
import X.C2241511ChW;
import X.C2241631Chi;
import X.C2242281Cil;
import X.C2242301Cin;
import X.C2242661CjN;
import X.C2242671CjO;
import X.InterfaceC1853100yDJ;
import X.InterfaceC194819113u;
import X.InterfaceC2240611Cg4;
import X.InterfaceC2240651Cg8;
import X.InterfaceC2241121Cgt;
import X.InterfaceC2241331ChE;
import X.InterfaceC2241341ChF;
import X.InterfaceC2242241Cih;
import X.ViewOnClickListenerC2242151CiY;
import Y.ACallableS17S1000000_40;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.NoticeStableOptSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.UserCallbackType;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFrom;
import com.ss.android.ugc.aweme.socialnotice.bean.ViewNoticeStruct;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyModelStatusMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.network.MineCommentDeleteWorker;
import com.ss.android.ugc.aweme.socialnotice.network.MineDanmakuDeleteWorker;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2;
import com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionStableHelper;
import com.ss.android.ugc.aweme.socialnotice.view.viewholder.FansStatusHolder;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes44.dex */
public final class NotificationAdapterV2 extends BaseAdapter<BaseNotice> implements ByteXGenericLifecycleObserver {
    public int A;
    public final C2241631Chi B;
    public final Map<String, BaseNotice> C;
    public InterfaceC2242241Cih D;
    public InterfaceC2241331ChE E;
    public long F;
    public int G;
    public String H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final Set<String> f12724J;
    public String K;
    public InterfaceC2241341ChF L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f12725O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final List<String> T;
    public final C2240641Cg7 U;
    public Function1<? super Boolean, Unit> V;
    public final Map<String, Integer> W;

    /* renamed from: X, reason: collision with root package name */
    public final Set<String> f12726X;
    public final C2241141Cgv x;
    public final FragmentActivity y;
    public final Fragment z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void LLLLZIL() {
        InterfaceC2240611Cg4 interfaceC2240611Cg4 = ((C2240521Cfv) this.f12725O.getValue()).LIZ;
        if (interfaceC2240611Cg4 != null) {
            interfaceC2240611Cg4.LIZLLL();
        }
        ((LinkedHashMap) this.W).clear();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.G = 0;
        ((CompositeDisposable) this.N.getValue()).clear();
        if (NoticeStableOptSetting.LIZ()) {
            LightInteractionStableHelper.LIZIZ.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        List<T> list = this.mItems;
        BaseNotice baseNotice = null;
        if (list != 0) {
            baseNotice = (BaseNotice) CollectionsKt___CollectionsKt.getOrNull(list, i);
        }
        if (baseNotice instanceof C2240691CgC) {
            return BuildConfig.VERSION_CODE;
        }
        if (baseNotice != null && baseNotice.interactiveGeneralNoticeStruct != null) {
            return 20000;
        }
        return 10000;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<BaseNotice> list) {
        LLLLZIL();
        if (list == null) {
            return;
        }
        BaseNotice[] baseNoticeArr = (BaseNotice[]) LLLZ(list).toArray(new BaseNotice[0]);
        super.setData(CollectionsKt__CollectionsKt.mutableListOf(Arrays.copyOf(baseNoticeArr, baseNoticeArr.length)));
    }

    public final List<BaseNotice> LLLZ(List<? extends BaseNotice> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BaseNotice baseNotice = (BaseNotice) obj;
            if (TextUtils.isEmpty(baseNotice.getNid()) || !CollectionsKt___CollectionsKt.contains(this.f12726X, baseNotice.getNid())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int LLLZI(String str) {
        List<T> list = this.mItems;
        if (list != 0) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((BaseNotice) it.next()).getNid(), str)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        C2242671CjO c2242671CjO;
        InterfaceC1853100yDJ interfaceC1853100yDJ;
        C2242661CjN c2242661CjN;
        InterfaceC1853100yDJ interfaceC1853100yDJ2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C2242661CjN) && (c2242661CjN = (C2242661CjN) holder) != null && !C1853050yDE.LIZ() && (interfaceC1853100yDJ2 = c2242661CjN.C2) != null) {
            interfaceC1853100yDJ2.detach();
        }
        if ((holder instanceof C2242671CjO) && (c2242671CjO = (C2242671CjO) holder) != null && !C1853050yDE.LIZ() && (interfaceC1853100yDJ = c2242671CjO.y2) != null) {
            interfaceC1853100yDJ.detach();
        }
    }

    public static void LLLZL(BaseNotice baseNotice) {
        User user;
        CommentNotice commentNotice = baseNotice.getCommentNotice();
        if (commentNotice != null && commentNotice.isMineComment()) {
            MineCommentDeleteWorker.LIZ(baseNotice);
            return;
        }
        String awemeId = baseNotice.getAwemeId();
        if (awemeId != null && awemeId.length() != 0) {
            C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
            String uid = null;
            if (c2242301Cin != null && c2242301Cin.LJIILLIIL() != null) {
                C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
                if (c2242301Cin2 != null && (user = c2242301Cin2.getUser()) != null) {
                    uid = user.getUid();
                }
                if (Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                    MineDanmakuDeleteWorker.LIZ(baseNotice);
                    return;
                }
            }
        }
        if (baseNotice.getType() == 9065) {
            C158T.b.deleteNoticeWithType(baseNotice.getNid(), baseNotice.getType());
        } else if (C205160159n.LIZLLL()) {
            C158T.b.deleteNotice(baseNotice.getNid());
        } else {
            C158T.b.deleteNotice(baseNotice.getNid()).continueWith(new Continuation() { // from class: X.0Jj8
                @Override // bolts.Continuation
                public final Object then(Task<BaseResponse> task) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    if (task.isCompleted()) {
                        EventBusWrapper.post(new C504120Jj5());
                        return null;
                    }
                    return null;
                }
            });
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060198);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(parent.getContext());
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            appCompatTextView.setTextSize(13.0f);
            String str = this.H;
            if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                appCompatTextView.setText(str);
            } else {
                appCompatTextView.setText(R.string.__res_0x7f11226e);
            }
            DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
            builderNewBuilder.setEmptyView(appCompatTextView);
            dmtStatusView.setBuilder(builderNewBuilder);
        }
        return viewHolderOnCreateFooterViewHolder;
    }

    public final boolean LLLZIIL(int i, BaseNotice baseNotice) {
        Object objLIZ = C0B0K.a.LIZ("mark_read_notice_id");
        boolean z = false;
        if (objLIZ != null && Intrinsics.areEqual(objLIZ, baseNotice.getNid())) {
            return true;
        }
        if (baseNotice.noticeFrom == NoticeFrom.FROM_PRELOAD.getFrom() && !baseNotice.hasRead) {
            return false;
        }
        if (i > this.A - 1) {
            z = true;
        }
        baseNotice.setShowingPosition(i);
        if (!z) {
            if (((LinkedHashMap) this.C).get(baseNotice.getNid()) != null) {
                return true;
            }
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 10000) {
            if (i != 10002) {
                if (i != 20000) {
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return new C1830150xcI(context);
                }
                return LLLLZLLIL(i, parent);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d04fd, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            FansStatusHolder fansStatusHolder = new FansStatusHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            fansStatusHolder.g = FansStatusHolder.NoticeListType.NOTIFICATION;
            return fansStatusHolder;
        }
        return LLLLZLLIL(i, parent);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder LLLLZLLIL(int r7, android.view.ViewGroup r8) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "notice_pss_holder_inflate_duration"
            X.1Cgt r3 = X.C159V.LIZ(r0)
            java.lang.String r1 = "fragment_version"
            java.lang.String r0 = "V2"
            r3.LIZJ(r1, r0)
            r0 = 10000(0x2710, float:1.4013E-41)
            r5 = 2131559716(0x7f0d0524, float:1.8744784E38)
            java.lang.String r1 = "holder"
            r4 = 0
            r2 = 1
            if (r7 == r0) goto L8a
            r0 = 20000(0x4e20, float:2.8026E-41)
            if (r7 == r0) goto L3c
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r5, r8, r4)
            if (r1 == 0) goto Lc8
            X.1CjO r4 = new X.1CjO
            androidx.fragment.app.FragmentActivity r0 = r6.y
            r4.<init>(r1, r0)
        L31:
            boolean r0 = r4.x2()
            if (r0 != r2) goto L3b
            X.1Cg7 r0 = r6.U
            r4.d = r0
        L3b:
            return r4
        L3c:
            r3.start()
            java.lang.String r0 = "InteractiveGeneralNotificationHolder"
            r3.LIZJ(r1, r0)
            android.content.Context r5 = r8.getContext()
            X.1Chj r1 = new X.1Chj
            r1.<init>()
            com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveTransmitType r0 = com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveTransmitType.GENERAL
            X.1Chl r0 = r1.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r0.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131559717(0x7f0d0525, float:1.8744786E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r8, r4)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            androidx.fragment.app.FragmentActivity r1 = r6.y
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.1CjN r4 = new X.1CjN
            r4.<init>(r5, r1)
            X.1Chi r0 = r6.B
            r4.j = r0
            boolean r0 = r6.Q
            r0 = r0 ^ 1
            r3.stop(r0)
            r6.Q = r2
            goto L31
        L8a:
            r3.start()
            java.lang.String r0 = "InteractiveNotificationHolder"
            r3.LIZJ(r1, r0)
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r5, r8, r4)
            if (r1 == 0) goto Lc8
            X.1CjO r4 = new X.1CjO
            androidx.fragment.app.FragmentActivity r0 = r6.y
            r4.<init>(r1, r0)
            X.1Chi r0 = r6.B
            r4.j = r0
            kotlin.Lazy r0 = r6.M
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            r4.u1 = r0
            androidx.fragment.app.Fragment r0 = r6.z
            r4.v1 = r0
            java.util.Set<java.lang.String> r0 = r6.f12724J
            r4.C1 = r0
            boolean r0 = r6.P
            r0 = r0 ^ 1
            r3.stop(r0)
            r6.P = r2
            goto L31
        Lc8:
            X.0xcI r4 = new X.0xcI
            android.content.Context r1 = r8.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.<init>(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2.LLLLZLLIL(int, android.view.ViewGroup):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public final void LLLLZLLLI(BaseNotice baseNotice, INoticeMobParams iNoticeMobParams) {
        if (baseNotice == null) {
            return;
        }
        LLLZL(baseNotice);
        int iLLLZI = LLLZI(baseNotice.getNid());
        String str = "";
        int iIntValue = -1;
        if (iLLLZI < 0) {
            Map<String, Integer> map = this.W;
            String nid = baseNotice.getNid();
            if (nid == null) {
                nid = "";
            }
            Integer num = (Integer) ((LinkedHashMap) map).get(nid);
            if (num != null) {
                iLLLZI = num.intValue();
            } else {
                iLLLZI = -1;
            }
        }
        C2241281Ch9.LJFF(iLLLZI, baseNotice);
        int iLLLZI2 = LLLZI(baseNotice.getNid());
        if (iLLLZI2 >= 0) {
            this.mItems.remove(iLLLZI2);
            if (this.mItems.isEmpty()) {
                notifyDataSetChanged();
            } else {
                notifyItemRemoved(iLLLZI2);
            }
            int i = this.A - 1;
            if (iLLLZI2 <= i) {
                this.A = i;
            }
        }
        InterfaceC2241341ChF interfaceC2241341ChF = this.L;
        if (interfaceC2241341ChF != null) {
            interfaceC2241341ChF.LIZ(baseNotice);
        }
        String nid2 = baseNotice.getNid();
        if (nid2 != null) {
            Task.callInBackground(new ACallableS17S1000000_40(nid2, 3));
        }
        if (iLLLZI2 >= 0) {
            iIntValue = iLLLZI2;
        } else {
            Map<String, Integer> map2 = this.W;
            String nid3 = baseNotice.getNid();
            if (nid3 != null) {
                str = nid3;
            }
            Integer num2 = (Integer) ((LinkedHashMap) map2).get(str);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
        }
        LLLZIL(baseNotice, iIntValue, iNoticeMobParams);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        BaseNotice baseNotice;
        final FansStatusHolder fansStatusHolder;
        C2241511ChW c2241511ChW;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<T> list = this.mItems;
        if (list != 0 && (baseNotice = (BaseNotice) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            int basicItemViewType = getBasicItemViewType(i);
            if (basicItemViewType != 10000) {
                if (basicItemViewType != 10002) {
                    if (basicItemViewType == 20000) {
                        LLLLZLL(baseNotice, holder, i, basicItemViewType);
                        return;
                    }
                    return;
                }
                Integer numValueOf = null;
                if (!(holder instanceof FansStatusHolder) || (fansStatusHolder = (FansStatusHolder) holder) == null) {
                    return;
                }
                int iLJ = C2241431ChO.LJ(this.x);
                C2241141Cgv c2241141Cgv = this.x;
                if (c2241141Cgv != null && (c2241511ChW = c2241141Cgv.a) != null) {
                    numValueOf = Integer.valueOf(c2241511ChW.LIZ);
                }
                if (!(baseNotice instanceof C2240691CgC)) {
                    return;
                }
                ((DmtDefaultView) fansStatusHolder.f.getValue()).setStatus(C159C.LIZ(iLJ, numValueOf));
                int i2 = ((C2240691CgC) baseNotice).LIZ;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            fansStatusHolder.i2().setVisibility(8);
                            ((DmtLoadingLayout) fansStatusHolder.e.getValue()).setVisibility(8);
                            ((View) fansStatusHolder.f.getValue()).setVisibility(8);
                            return;
                        } else {
                            fansStatusHolder.i2().setVisibility(8);
                            ((DmtLoadingLayout) fansStatusHolder.e.getValue()).setVisibility(8);
                            ((View) fansStatusHolder.f.getValue()).setVisibility(0);
                            return;
                        }
                    }
                    fansStatusHolder.i2().setVisibility(8);
                    ((DmtLoadingLayout) fansStatusHolder.e.getValue()).setVisibility(0);
                    ((View) fansStatusHolder.f.getValue()).setVisibility(8);
                    return;
                }
                if (i == 0) {
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "FansStatusHolder_bind");
                    transmitHandler.post(new Runnable() { // from class: X.0xVb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Function0<Unit> function0 = fansStatusHolder.b;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                    return;
                } else {
                    fansStatusHolder.i2().setVisibility(0);
                    ((DmtLoadingLayout) fansStatusHolder.e.getValue()).setVisibility(8);
                    ((View) fansStatusHolder.f.getValue()).setVisibility(8);
                    return;
                }
            }
            LLLLZLL(baseNotice, holder, i, basicItemViewType);
        }
    }

    public static final void LLLZLL(int i, BaseNotice baseNotice, String str) {
        String imprId;
        if (baseNotice.logPbBean != null) {
            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("2999");
            String strRelease = StringBuilderCache.release(sb);
            LogPbBean logPbBean = baseNotice.logPbBean;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            iRequestIdServiceLJ.LIZJ(i, strRelease, imprId);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0290 A[Catch: Exception -> 0x02a6, LOOP:2: B:153:0x028a->B:155:0x0290, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x02a6, blocks: (B:139:0x0249, B:141:0x024f, B:143:0x0255, B:148:0x026c, B:150:0x027a, B:152:0x0282, B:153:0x028a, B:155:0x0290, B:145:0x0259, B:146:0x025e), top: B:177:0x0249 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLZIL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r11, int r12, com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams r13) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2.LLLZIL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, int, com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams):void");
    }

    public final void LLLLZLL(BaseNotice baseNotice, RecyclerView.ViewHolder viewHolder, int i, int i2) {
        boolean z;
        C2242671CjO c2242671CjO;
        C2242661CjN c2242661CjN;
        String aid;
        Aweme aweme;
        C2242301Cin c2242301Cin;
        String aid2;
        Aweme aweme2;
        String aid3;
        Aweme aweme3;
        boolean zLLLZIIL = LLLZIIL(i, baseNotice);
        boolean z2 = false;
        if (this.F != 0 && this.G <= 1) {
            if (baseNotice.getCreateTime() <= this.F) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = zLLLZIIL;
        }
        Object objLIZ = C0B0K.a.LIZ("mark_read_notice_id");
        if (objLIZ == null || !Intrinsics.areEqual(objLIZ, baseNotice.getNid())) {
            z2 = z;
        }
        INoticeMobParams iNoticeMobParams = null;
        if (C2241431ChO.LIZ(this.x) == 1) {
            DiggNotice diggNotice = baseNotice.getDiggNotice();
            if (diggNotice != null && diggNotice.getAweme() != null) {
                DiggNotice diggNotice2 = baseNotice.getDiggNotice();
                if (diggNotice2 != null && (aweme3 = diggNotice2.getAweme()) != null) {
                    aid3 = aweme3.getAid();
                } else {
                    aid3 = null;
                }
                LLLZLL(i, baseNotice, aid3);
            } else if (baseNotice.getType() == 41 && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && c2242301Cin.getAweme() != null) {
                C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
                if (c2242301Cin2 != null && (aweme2 = c2242301Cin2.getAweme()) != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                LLLZLL(i, baseNotice, aid2);
            } else {
                ViewNoticeStruct viewNotice = baseNotice.getViewNotice();
                if (viewNotice != null && viewNotice.getAweme() != null) {
                    ViewNoticeStruct viewNotice2 = baseNotice.getViewNotice();
                    if (viewNotice2 != null && (aweme = viewNotice2.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    LLLZLL(i, baseNotice, aid);
                }
            }
        }
        InterfaceC2241121Cgt interfaceC2241121CgtLIZ = C159V.LIZ("notice_pss_holder_bind_duration");
        if (i2 != 10000) {
            if (i2 == 20000 && (viewHolder instanceof C2242661CjN) && (c2242661CjN = (C2242661CjN) viewHolder) != null) {
                interfaceC2241121CgtLIZ.start();
                interfaceC2241121CgtLIZ.LIZJ("holder", "InteractiveGeneralNotificationHolder");
                interfaceC2241121CgtLIZ.LIZJ("fragment_version", "V2");
                c2242661CjN.S = (User) this.M.getValue();
                c2242661CjN.C3 = this.T;
                c2242661CjN.T = this.z;
                c2242661CjN.i = Boolean.valueOf(z2);
                c2242661CjN.e = this.K;
                Map<String, BaseNotice> map = this.C;
                C2241631Chi c2241631Chi = this.B;
                if (c2241631Chi != null) {
                    iNoticeMobParams = c2241631Chi.LIZ.LIZ;
                }
                c2242661CjN.c = map;
                c2242661CjN.h2(baseNotice, zLLLZIIL, iNoticeMobParams);
                interfaceC2241121CgtLIZ.stop(!this.S);
                this.S = true;
            }
        } else if ((viewHolder instanceof C2242671CjO) && (c2242671CjO = (C2242671CjO) viewHolder) != null) {
            interfaceC2241121CgtLIZ.start();
            interfaceC2241121CgtLIZ.LIZJ("holder", "InteractiveNotificationHolder");
            interfaceC2241121CgtLIZ.LIZJ("fragment_version", "V2");
            c2242671CjO.C1 = this.f12724J;
            c2242671CjO.i = Boolean.valueOf(z2);
            c2242671CjO.e = this.K;
            Map<String, BaseNotice> map2 = this.C;
            C2241631Chi c2241631Chi2 = this.B;
            if (c2241631Chi2 != null) {
                iNoticeMobParams = c2241631Chi2.LIZ.LIZ;
            }
            c2242671CjO.c = map2;
            c2242671CjO.h2(baseNotice, zLLLZIIL, iNoticeMobParams);
            interfaceC2241121CgtLIZ.stop(!this.R);
            this.R = true;
        }
        if (NoticeConsistencyModelStatusMonitorExp.LIZ()) {
            C194880116d.LIZIZ(baseNotice, zLLLZIIL, C2241431ChO.LJ(this.x));
        }
        InterfaceC2242241Cih interfaceC2242241Cih = this.D;
        if (interfaceC2242241Cih != null && (viewHolder instanceof ViewOnClickListenerC2242151CiY)) {
            ((ViewOnClickListenerC2242151CiY) viewHolder).h = interfaceC2242241Cih;
        }
        InterfaceC2241121Cgt interfaceC2241121CgtLIZIZ = C159V.LIZIZ();
        if (Intrinsics.areEqual(baseNotice.loadMethod, "update")) {
            if (interfaceC2241121CgtLIZIZ != null) {
                interfaceC2241121CgtLIZIZ.LIZJ("fragment_version", "V2");
                interfaceC2241121CgtLIZIZ.stop(true);
                return;
            }
            return;
        }
        if (interfaceC2241121CgtLIZIZ == null) {
            return;
        }
        interfaceC2241121CgtLIZIZ.LIZIZ("bind_first_cache_notice_stage");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2$2] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.1Cg7] */
    public NotificationAdapterV2(C2241141Cgv c2241141Cgv, FragmentActivity activity, Fragment fragment, int i, C2241631Chi c2241631Chi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = c2241141Cgv;
        this.y = activity;
        this.z = fragment;
        this.A = i;
        this.B = c2241631Chi;
        this.C = new LinkedHashMap();
        this.f12724J = new HashSet();
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(633));
        this.N = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(632));
        this.f12725O = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 546));
        this.T = new ArrayList();
        String strLIZIZ = C2241431ChO.LIZIZ(c2241141Cgv);
        String strLIZLLL = C2241431ChO.LIZLLL(c2241141Cgv);
        C2242281Cil.LIZ = strLIZIZ;
        C2242281Cil.LIZIZ = strLIZLLL;
        this.A = RangesKt___RangesKt.coerceAtLeast(this.A, 0);
        fragment.getLifecycle().addObserver(this);
        C19471010zp.LIZIZ.LJIIIZ(C08CP.LIZ(new ALambdaS924S0100000_40(this, 219)), new InterfaceC194819113u() { // from class: com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2.2
            @Override // X.InterfaceC194819113u
            public final User LIZ(String str) {
                Sequence sequenceAsSequence;
                Sequence map;
                String uid;
                Collection collection = NotificationAdapterV2.this.mItems;
                Object obj = null;
                if (collection == null || (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(collection)) == null || (map = SequencesKt___SequencesKt.map(sequenceAsSequence, AFLambdaS396S0000000_38.get$arr$(708))) == null) {
                    return null;
                }
                Iterator it = map.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    User user = (User) next;
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(uid, str)) {
                        obj = next;
                        break;
                    }
                }
                return (User) obj;
            }

            @Override // X.InterfaceC194819113u
            public final void LIZIZ(User user, UserCallbackType userCallbackType) {
                Collection collection = NotificationAdapterV2.this.mItems;
                if (collection != null) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        User userLIZIZ = C2240821CgP.LIZIZ((BaseNotice) it.next());
                        if (userLIZIZ != null && Intrinsics.areEqual(user.getUid(), userLIZIZ.getUid()) && userCallbackType != null) {
                            int i2 = C194817113s.LIZ[userCallbackType.ordinal()];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    userLIZIZ.setFollowStatus(user.getFollowStatus());
                                }
                            } else {
                                userLIZIZ.setRemarkName(UserNameUtils.LIZLLL(user));
                            }
                        }
                    }
                }
            }
        });
        this.U = new InterfaceC2240651Cg8() { // from class: X.1Cg7
            @Override // X.InterfaceC2240651Cg8
            public final void LIZ(int i2, View view, INoticeMobParams iNoticeMobParams) {
                BaseNotice baseNotice;
                Map<String, String> map;
                Object next;
                long jLIZIZ;
                NotificationAdapterV2 notificationAdapterV2 = this.LIZ;
                List<T> list = notificationAdapterV2.mItems;
                if (list != 0 && (baseNotice = (BaseNotice) CollectionsKt___CollectionsKt.getOrNull(list, i2)) != null) {
                    CommentNotice commentNotice = baseNotice.getCommentNotice();
                    if (commentNotice != null && commentNotice.getCommentType() == 33) {
                        return;
                    }
                    C2240521Cfv c2240521Cfv = (C2240521Cfv) notificationAdapterV2.f12725O.getValue();
                    c2240521Cfv.getClass();
                    Iterator<T> it = c2240521Cfv.LIZIZ.iterator();
                    while (true) {
                        map = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((InterfaceC2240611Cg4) next).LIZJ(), C2240521Cfv.LIZ(baseNotice))) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InterfaceC2240611Cg4 interfaceC2240611Cg4 = (InterfaceC2240611Cg4) next;
                    c2240521Cfv.LIZ = interfaceC2240611Cg4;
                    if (interfaceC2240611Cg4 != null) {
                        interfaceC2240611Cg4.LIZ(baseNotice, i2, iNoticeMobParams);
                    }
                    String strLIZIZ2 = C2241431ChO.LIZIZ(notificationAdapterV2.x);
                    String strLIZLLL2 = C2241431ChO.LIZLLL(notificationAdapterV2.x);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C2242281Cil.LIZ(eventMapBuilderNewBuilder, baseNotice);
                    if (baseNotice.getInteractiveGeneralNoticeStruct() != null) {
                        C1069970dqC.LIZ(eventMapBuilderNewBuilder, baseNotice, "notification_message_inner_message_more");
                    }
                    String strLJ = C2241731Chs.LJ(baseNotice);
                    if (!TextUtils.isEmpty(strLJ)) {
                        eventMapBuilderNewBuilder.appendParam("account_type", strLJ);
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
                    eventMapBuilderNewBuilder.appendParam("enter_from", strLIZIZ2);
                    eventMapBuilderNewBuilder.appendParam("previous_page", strLIZLLL2);
                    if (C205136158p.LIZIZ(baseNotice) == null) {
                        jLIZIZ = 0L;
                    } else {
                        jLIZIZ = C205136158p.LIZIZ(baseNotice);
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", jLIZIZ);
                    eventMapBuilderNewBuilder.appendParamIfNotNull("pic_from_source", C2241731Chs.LJII(baseNotice));
                    if (iNoticeMobParams != null) {
                        map = iNoticeMobParams.toMap();
                    }
                    eventMapBuilderNewBuilder.appendParam(map);
                    if (TextUtils.equals(strLIZIZ2, "personal_homepage_notification_page")) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_notification_message_inner_message_more", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "logNoticeMore", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V", ProfileManager.VERSION);
                        return;
                    } else {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_inner_message_more", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "logNoticeMore", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V", ProfileManager.VERSION);
                        return;
                    }
                }
                CrashlyticsWrapper.log(4, "NotificationAdapterV2", "showLongClickDialogStrategy: The value of position is invalid");
            }
        };
        this.W = new LinkedHashMap();
        this.f12726X = new LinkedHashSet();
    }
}
