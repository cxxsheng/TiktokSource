package com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter;

import X.AbstractC1858830yMY;
import X.AbstractC1859050yMu;
import X.AbstractC1859570yNk;
import X.AbstractC1859580yNl;
import X.C0B7U;
import X.C0K8O;
import X.C0KHF;
import X.C1435805cv;
import X.C1511405p7;
import X.C1720520ulT;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1747190vSU;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1858680yMJ;
import X.C1858690yMK;
import X.C1858740yMP;
import X.C1858750yMQ;
import X.C1858760yMR;
import X.C1858770yMS;
import X.C1858820yMX;
import X.C1858890yMe;
import X.C1858930yMi;
import X.C1858990yMo;
import X.C1859020yMr;
import X.C1859030yMs;
import X.C1859070yMw;
import X.C1859600yNn;
import X.C1859610yNo;
import X.C1859640yNr;
import X.C1866710yZG;
import X.C20553215Nv;
import X.C504220JjF;
import X.C579310Mh4;
import X.InterfaceC1512505pI;
import X.InterfaceC1858980yMn;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.FoldManager;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewCellSession;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.InteractiveNoticeViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageSession;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.sdk.widget.BadgeTextView;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellSession;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchMessage;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class NewSessionListAdapter extends BaseAdapter<Object> implements C0B7U {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final TransmitHandler D;
    public InterfaceC1512505pI E;
    public final LifecycleOwner x;
    public RecyclerView y;
    public final Set<String> z;

    @Override // X.C0B7U
    public final List<Long> LLJLILLLLZIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return super.getBasicItemCount();
    }

    public final RecyclerView LLLLZLL() {
        RecyclerView recyclerView = this.y;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLL(InterfaceC1512505pI interfaceC1512505pI) {
        this.o = interfaceC1512505pI;
        this.E = interfaceC1512505pI;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
    }

    public final void LLLLZLLIL(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.y = recyclerView;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView.getContext(), R.color.__res_0x7f060198);
        LLLLLJIL(R.string.__res_0x7f1143f6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C1859030yMs) {
            ((C1859020yMr) holder).detachView();
            return;
        }
        if (holder instanceof InterfaceC1858980yMn) {
            ((InterfaceC1858980yMn) holder).detachView();
        } else if (holder instanceof AbstractC1858830yMY) {
            ((AbstractC1858830yMY) holder).detachView();
        } else {
            if (!(holder instanceof WorkBenchViewHolder)) {
                return;
            }
            holder.getClass();
        }
    }

    public NewSessionListAdapter(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.x = lifecycleOwner;
        new ArrayList();
        new LinkedHashSet();
        this.z = new HashSet();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(275));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(277));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(276));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NewSessionListAdapter_<init>_uiHandler");
        this.D = transmitHandler;
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 374);
        new ListUpdateCallback(this, aLambdaS913S0100000_29) { // from class: X.0DYL
            public final NewSessionListAdapter a;
            public final Function1<Integer, Integer> b;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(this, "adapter");
                Intrinsics.checkNotNullParameter(aLambdaS913S0100000_29, "positionMapper");
                this.a = this;
                this.b = aLambdaS913S0100000_29;
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                if (i2 == 0) {
                    return;
                }
                this.a.notifyItemRangeInserted(this.b.invoke(Integer.valueOf(i)).intValue(), i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                this.a.notifyItemRangeRemoved(this.b.invoke(Integer.valueOf(i)).intValue(), i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                this.a.notifyItemMoved(this.b.invoke(Integer.valueOf(i)).intValue(), this.b.invoke(Integer.valueOf(i2)).intValue());
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                this.a.notifyItemRangeChanged(this.b.invoke(Integer.valueOf(i)).intValue(), i2, obj);
            }
        };
        new C504220JjF(AFLambdaS449S0000000_36.get$arr$(36));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < 0) {
            return 10001;
        }
        Object obj = this.mItems.get(i);
        if (obj instanceof AbstractC1859580yNl) {
            return 10007;
        }
        if (obj instanceof AbstractC1859050yMu) {
            if (obj instanceof EnterGroupReviewCellSession) {
                return 10011;
            }
            if (obj instanceof C1859640yNr) {
                return 10009;
            }
            if (obj instanceof AbstractC1859570yNk) {
                return 10008;
            }
            if (obj instanceof SubscriptionMessageSession) {
                return 10013;
            }
            if (obj instanceof WorkBenchCellSession) {
                return 10016;
            }
            if (!(obj instanceof C1858690yMK) && !(obj instanceof C1858680yMJ)) {
                FoldManager.LJFF.getValue().contains(obj.getClass());
                return BuildConfig.VERSION_CODE;
            }
            return 10017;
        }
        return 99999;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Object> list) throws JSONException {
        super.setData(list);
        if (list != null && list.size() > 0) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (obj instanceof C1859640yNr) {
                    int iLJJII = ((AbstractC1859050yMu) obj).LJJII();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("pos", i);
                    jSONObject.put("unread_count", iLJJII);
                    C1866710yZG.LJI("im_strangerlist_stranger_session_pos", jSONObject);
                    return;
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String strLJIIZILJ;
        Message lastMessage;
        boolean z;
        Integer numValueOf;
        boolean z2;
        AbstractC1859050yMu abstractC1859050yMu;
        String strLIZJ;
        C1859070yMw c1859070yMwLJJIJL;
        List<Integer> list;
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1859030yMs) {
            C1859030yMs c1859030yMs = (C1859030yMs) holder;
            c1859030yMs.h2(this.x);
            AbstractC1859050yMu abstractC1859050yMu2 = c1859030yMs.y;
            if (abstractC1859050yMu2 != null) {
                strLJIIZILJ = abstractC1859050yMu2.LJIIZILJ();
            } else {
                strLJIIZILJ = null;
            }
            if (strLJIIZILJ != null && !((HashSet) this.z).contains(strLJIIZILJ)) {
                ((HashSet) this.z).add(strLJIIZILJ);
            }
            if (c1859030yMs.w.booleanValue() && strLJIIZILJ != null && !((Set) this.A.getValue()).contains(strLJIIZILJ)) {
                Conversation conversationG2 = c1859030yMs.G2();
                if (conversationG2 != null) {
                    String conversationId = conversationG2.getConversationId();
                    if (ConversationExtKt.LJZI(conversationG2)) {
                        str = "creator_fans";
                    } else {
                        str = "fans";
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D.LJJIFFI("group_type", str);
                    C1866710yZG.LJFF("show_group_owner_active_guide", c1849320y7D.builder());
                }
                ((Set) this.A.getValue()).add(strLJIIZILJ);
            }
            AbstractC1859050yMu abstractC1859050yMu3 = c1859030yMs.y;
            if (abstractC1859050yMu3 instanceof C1747190vSU) {
                C1747190vSU c1747190vSU = (C1747190vSU) abstractC1859050yMu3;
                if (c1747190vSU.LJLIIIL() && !((Set) this.B.getValue()).contains(c1747190vSU.v)) {
                    ((Set) this.B.getValue()).add(c1747190vSU.v);
                    c1747190vSU.LJLI(false);
                }
            } else if (abstractC1859050yMu3 instanceof ChatSession) {
                ChatSession chatSession = (ChatSession) abstractC1859050yMu3;
                if (!((Set) this.C.getValue()).contains(chatSession.LJIIZILJ()) && (chatSession.C == 30 || ((abstractC1859050yMu = c1859030yMs.y) != null && (strLIZJ = C20553215Nv.LIZIZ.LIZJ(abstractC1859050yMu.LJIIZILJ())) != null && !strLIZJ.equals("noValue")))) {
                    String conversationId2 = chatSession.v;
                    String str2 = C1848800y6N.LIZ;
                    Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                    C1848800y6N.LL(conversationId2, "continued_chat");
                    ((Set) this.C.getValue()).add(chatSession.LJIIZILJ());
                } else {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(strLJIIZILJ);
                    if (conversationLJII != null) {
                        if (conversationLJII.isLastHintMessageUpdated()) {
                            lastMessage = conversationLJII.getLastHintMessage();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("use lastHintMessage, is null: ");
                            if (lastMessage == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            sb.append(z2);
                            IMLog.i(StringBuilderCache.release(sb));
                        } else {
                            lastMessage = conversationLJII.getLastMessage();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("use lastMessage, is null: ");
                            if (lastMessage == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb2.append(z);
                            IMLog.i(StringBuilderCache.release(sb2));
                        }
                        if (lastMessage != null) {
                            Object contentObj = lastMessage.getContentObj();
                            if (contentObj == null) {
                                contentObj = C1754270vdu.LIZIZ().LJLIL(lastMessage, true);
                            }
                            if (!(contentObj instanceof BaseContent)) {
                                contentObj = null;
                            }
                            BaseContent baseContent = (BaseContent) contentObj;
                            if (baseContent != null && (numValueOf = Integer.valueOf(baseContent.getType())) != null && numValueOf.intValue() == 11900) {
                                String conversationId3 = chatSession.v;
                                String str3 = C1848800y6N.LIZ;
                                Intrinsics.checkNotNullParameter(conversationId3, "conversationId");
                                C1848800y6N.LL(conversationId3, "related_room");
                            }
                        }
                    }
                }
            }
            if (abstractC1859050yMu3 != null && (c1859070yMwLJJIJL = abstractC1859050yMu3.LJJIJL()) != null && (list = c1859070yMwLJJIJL.LJIIL) != null && list.contains(33)) {
                ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
                SessionPageEventUtils.LJIIIZ(abstractC1859050yMu3.LJIIZILJ());
                return;
            }
            return;
        }
        if (holder instanceof InterfaceC1858980yMn) {
            ((InterfaceC1858980yMn) holder).n();
        } else if (holder instanceof AbstractC1858830yMY) {
            ((AbstractC1858830yMY) holder).h2(this.x);
        } else {
            if (!(holder instanceof WorkBenchViewHolder)) {
                return;
            }
            ((WorkBenchViewHolder) holder).n();
        }
    }

    public C1859030yMs LLLLZIL(View view, C0B7U callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new C1859030yMs(view, callback, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateBasicViewHolder(android.view.ViewGroup r12, int r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter.onCreateBasicViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder holder, final int i) {
        List<WorkBenchCellModel> cardsInfo;
        long jLongValue;
        long jLongValue2;
        String content;
        String markContent;
        WorkBenchMessage cardsInfo2;
        Long timeStamp;
        WorkBenchMessage cardsInfo3;
        WorkBenchMessage cardsInfo4;
        int iLJJII;
        Intrinsics.checkNotNullParameter(holder, "holder");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int basicItemViewType = getBasicItemViewType(i);
        if (basicItemViewType != 10002) {
            if (basicItemViewType != 10011) {
                if (basicItemViewType != 10013) {
                    if (basicItemViewType != 10016) {
                        if (basicItemViewType != 10017) {
                            switch (basicItemViewType) {
                                case 10007:
                                    Object obj = this.mItems.get(i);
                                    if ((obj instanceof AbstractC1859580yNl) && (holder instanceof InteractiveNoticeViewHolder)) {
                                        InteractiveNoticeViewHolder interactiveNoticeViewHolder = (InteractiveNoticeViewHolder) holder;
                                        AbstractC1859580yNl session = (AbstractC1859580yNl) obj;
                                        interactiveNoticeViewHolder.getClass();
                                        Intrinsics.checkNotNullParameter(session, "session");
                                        interactiveNoticeViewHolder.j = session;
                                        interactiveNoticeViewHolder.k = i;
                                        AvatarImageView avatarImageViewI2 = interactiveNoticeViewHolder.i2();
                                        interactiveNoticeViewHolder.i2().getHierarchy().setPlaceholderImage(R.color.__res_0x7f060040, ScalingUtils.ScaleType.CENTER_CROP);
                                        if (avatarImageViewI2 != null) {
                                            if (session.LIZJ() instanceof UrlModel) {
                                                Object objLIZJ = session.LIZJ();
                                                Intrinsics.checkNotNull(objLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.model.UrlModel");
                                                ImFrescoHelper.LIZ(avatarImageViewI2, (UrlModel) objLIZJ, "InteractiveNoticeViewHolder");
                                            } else if (session.LIZJ() != null) {
                                                AppImageUri appImageUriLIZJ = session.LIZJ();
                                                Intrinsics.checkNotNull(appImageUriLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.model.AppImageUri");
                                                ImFrescoHelper.LJJIIZ(avatarImageViewI2, appImageUriLIZJ, "InteractiveNoticeViewHolder1");
                                            }
                                            if (!TextUtils.isEmpty(session.LJIIIZ())) {
                                                C1435805cv.LIZIZ(interactiveNoticeViewHolder.i2(), session.LJIIIZ());
                                            }
                                        }
                                        BadgeTextView badgeTextViewJ2 = interactiveNoticeViewHolder.j2();
                                        SkinResourceManager skinResourceManager = SkinResourceManager.INSTANCE;
                                        badgeTextViewJ2.setBackground(skinResourceManager.getDotBackground(interactiveNoticeViewHolder.itemView.getContext(), R.drawable.im_bubble_bg));
                                        interactiveNoticeViewHolder.j2().setTextColor(skinResourceManager.getBadgeTextColor(interactiveNoticeViewHolder.itemView.getContext(), R.color.BGPrimary));
                                        interactiveNoticeViewHolder.k2().setImageDrawable(skinResourceManager.getDotBackground(interactiveNoticeViewHolder.itemView.getContext(), R.drawable.im_bottom_tab_dot));
                                        Object value = interactiveNoticeViewHolder.b.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                        ((TextView) value).setText(session.LJIIIZ());
                                        Object value2 = interactiveNoticeViewHolder.b.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ba2));
                                        sb.append(',');
                                        sb.append(session.LJIIIZ());
                                        C1435805cv.LIZJ((View) value2, StringBuilderCache.release(sb));
                                        if (!TextUtils.isEmpty(session.LJFF())) {
                                            Object value3 = interactiveNoticeViewHolder.c.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                                            ((TextView) value3).setText(session.LJFF());
                                            Object value4 = interactiveNoticeViewHolder.c.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                                            ((View) value4).requestLayout();
                                            Object value5 = interactiveNoticeViewHolder.h.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                                            ((View) value5).setVisibility(0);
                                        } else {
                                            Object value6 = interactiveNoticeViewHolder.h.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                                            ((View) value6).setVisibility(8);
                                        }
                                        if (session.LJJII() > 0) {
                                            interactiveNoticeViewHolder.j2().setVisibility(0);
                                            Object value7 = interactiveNoticeViewHolder.g.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                                            ((View) value7).setVisibility(0);
                                            Object value8 = interactiveNoticeViewHolder.d.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                                            ((ImageView) value8).setVisibility(8);
                                            interactiveNoticeViewHolder.k2().setVisibility(8);
                                            interactiveNoticeViewHolder.j2().setBadgeCount(session.LJJII());
                                        } else if (session.LJIILIIL() == 1) {
                                            interactiveNoticeViewHolder.j2().setVisibility(8);
                                            Object value9 = interactiveNoticeViewHolder.d.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                                            ((ImageView) value9).setVisibility(8);
                                            Object value10 = interactiveNoticeViewHolder.g.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                                            ((View) value10).setVisibility(0);
                                            interactiveNoticeViewHolder.k2().setVisibility(0);
                                        } else {
                                            interactiveNoticeViewHolder.j2().setVisibility(8);
                                            interactiveNoticeViewHolder.k2().setVisibility(8);
                                            Object value11 = interactiveNoticeViewHolder.g.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                            ((View) value11).setVisibility(8);
                                            Object value12 = interactiveNoticeViewHolder.d.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                                            ((ImageView) value12).setVisibility(0);
                                            Object value13 = interactiveNoticeViewHolder.c.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                                            ((TextView) value13).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(interactiveNoticeViewHolder.itemView.getContext(), R.color.__res_0x7f060198));
                                        }
                                        if (interactiveNoticeViewHolder.j2().getVisibility() == 0 && session.LJJII() > 0) {
                                            iLJJII = session.LJJII();
                                        } else {
                                            iLJJII = 0;
                                        }
                                        RedPointReporter.a.LJIIIIZZ(session, iLJJII);
                                        C1511405p7.LIZIZ(interactiveNoticeViewHolder.itemView);
                                        Object value14 = interactiveNoticeViewHolder.i.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                                        ((View) value14).setVisibility(0);
                                        if (C1858890yMe.LIZ) {
                                            Object value15 = interactiveNoticeViewHolder.i.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                                            ((View) value15).setVisibility(8);
                                            break;
                                        }
                                    }
                                    break;
                                case 10008:
                                    Object obj2 = this.mItems.get(i);
                                    if ((obj2 instanceof AbstractC1859570yNk) && (holder instanceof C1858820yMX)) {
                                        ((AbstractC1858830yMY) holder).i2((AbstractC1859050yMu) obj2, i);
                                        break;
                                    }
                                    break;
                                case 10009:
                                    Object obj3 = this.mItems.get(i);
                                    if ((obj3 instanceof C1859640yNr) && (holder instanceof C1858760yMR)) {
                                        ((AbstractC1858830yMY) holder).i2((AbstractC1859050yMu) obj3, i);
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            Object obj4 = this.mItems.get(i);
                            if ((obj4 instanceof C1858680yMJ) && (holder instanceof C1858740yMP)) {
                                ((AbstractC1858830yMY) holder).i2((AbstractC1859050yMu) obj4, i);
                            } else if ((obj4 instanceof C1858690yMK) && (holder instanceof C1858740yMP)) {
                                ((AbstractC1858830yMY) holder).i2((AbstractC1859050yMu) obj4, i);
                            }
                        }
                    } else {
                        Object obj5 = this.mItems.get(i);
                        if ((obj5 instanceof WorkBenchCellSession) && (holder instanceof WorkBenchViewHolder)) {
                            WorkBenchViewHolder workBenchViewHolder = (WorkBenchViewHolder) holder;
                            WorkBenchCellSession session2 = (WorkBenchCellSession) obj5;
                            workBenchViewHolder.getClass();
                            Intrinsics.checkNotNullParameter(session2, "session");
                            workBenchViewHolder.h = session2;
                            workBenchViewHolder.i = i;
                            SpannableString spannableString = null;
                            if (session2.LJIILL() > 0) {
                                workBenchViewHolder.a.setBackground(new ColorDrawable(C579310Mh4.LIZIZ(R.color.__res_0x7f06001d)));
                            } else {
                                workBenchViewHolder.a.setBackground(null);
                            }
                            WorkBenchModel workBenchModelLJJJJZ = session2.LJJJJZ();
                            workBenchViewHolder.f = workBenchModelLJJJJZ;
                            if (workBenchModelLJJJJZ != null) {
                                cardsInfo = workBenchModelLJJJJZ.getCardsInfo();
                            } else {
                                cardsInfo = null;
                            }
                            workBenchViewHolder.g = C0KHF.LIZ(cardsInfo);
                            C1858990yMo c1858990yMo = workBenchViewHolder.d;
                            c1858990yMo.LJ(8, 8, 8, 0, true);
                            c1858990yMo.LIZIZ();
                            Pair<Long, Long> pairLJJJJZI = session2.LJJJJZI();
                            if (pairLJJJJZI != null) {
                                jLongValue = pairLJJJJZI.getFirst().longValue();
                                jLongValue2 = pairLJJJJZI.getSecond().longValue();
                            } else {
                                jLongValue = 0;
                                jLongValue2 = 0;
                            }
                            if (jLongValue > 0) {
                                workBenchViewHolder.d.LIZ((int) jLongValue, false);
                            } else {
                                workBenchViewHolder.d.LIZ((int) jLongValue2, true);
                            }
                            if (workBenchViewHolder.g != null) {
                                DmtTextView dmtTextView = workBenchViewHolder.b;
                                Context context = workBenchViewHolder.itemView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                WorkBenchCellModel workBenchCellModel = workBenchViewHolder.g;
                                if (workBenchCellModel != null && (cardsInfo4 = workBenchCellModel.getCardsInfo()) != null) {
                                    content = cardsInfo4.getContent();
                                } else {
                                    content = null;
                                }
                                WorkBenchCellModel workBenchCellModel2 = workBenchViewHolder.g;
                                if (workBenchCellModel2 != null && (cardsInfo3 = workBenchCellModel2.getCardsInfo()) != null) {
                                    markContent = cardsInfo3.getMarkContent();
                                } else {
                                    markContent = null;
                                }
                                if (content != null && !TextUtils.isEmpty(content)) {
                                    if (markContent != null && !TextUtils.isEmpty(markContent)) {
                                        spannableString = new SpannableString(content);
                                        try {
                                            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(markContent);
                                            Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                                            Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(content);
                                            Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                                            if (matcher.find()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060180)), matcher.start(), matcher.end(), 33);
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.wor12", "hig1", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    } else {
                                        spannableString = new SpannableString(content);
                                    }
                                }
                                dmtTextView.setText(spannableString);
                                WorkBenchCellModel workBenchCellModel3 = workBenchViewHolder.g;
                                if (workBenchCellModel3 != null && (cardsInfo2 = workBenchCellModel3.getCardsInfo()) != null && (timeStamp = cardsInfo2.getTimeStamp()) != null) {
                                    String createTimeDescriptionForSessionList = TimeUtils.getCreateTimeDescriptionForSessionList(workBenchViewHolder.itemView.getContext(), timeStamp.longValue() * 1000);
                                    if (!TextUtils.isEmpty(createTimeDescriptionForSessionList)) {
                                        DmtTextView dmtTextView2 = workBenchViewHolder.c;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(" · ");
                                        sb2.append(createTimeDescriptionForSessionList);
                                        dmtTextView2.setText(StringBuilderCache.release(sb2));
                                    } else {
                                        workBenchViewHolder.c.setText(createTimeDescriptionForSessionList);
                                    }
                                }
                            }
                            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(workBenchViewHolder.a, R.id.ldj);
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            if (session2.LJIILL() > 0) {
                                if (C1720520ulT.LIZJ) {
                                    C1511405p7.LIZ(R.drawable.im_bg_high_priority_cell_ripple_new_v1, workBenchViewHolder.a);
                                } else {
                                    C1511405p7.LIZ(R.drawable.im_bg_high_priority_cell_ripple, workBenchViewHolder.a);
                                }
                            } else {
                                C1511405p7.LIZIZ(workBenchViewHolder.a);
                            }
                            if (C1858890yMe.LIZ) {
                                workBenchViewHolder.e.setVisibility(8);
                            }
                        }
                    }
                } else {
                    Object obj6 = this.mItems.get(i);
                    if ((obj6 instanceof SubscriptionMessageSession) && (holder instanceof C1858770yMS)) {
                        ((AbstractC1858830yMY) holder).i2((AbstractC1859050yMu) obj6, i);
                    }
                }
            } else {
                Object obj7 = this.mItems.get(i);
                if ((obj7 instanceof EnterGroupReviewCellSession) && (holder instanceof C1858750yMQ)) {
                    ((AbstractC1858830yMY) holder).i2((AbstractC1859050yMu) obj7, i);
                }
            }
        } else {
            Object obj8 = this.mItems.get(i);
            if (holder instanceof C1859030yMs) {
                Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.session.BaseSession");
                ((C1859020yMr) holder).j2((AbstractC1859050yMu) obj8, i);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("bind one ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb3.append(' ');
        sb3.append(MessageListPerfMonitor.LJFF(0));
        IMLog.LIZIZ("ImLog_Perf", StringBuilderCache.release(sb3));
        if (MessageListPerfMonitor.LJFF(0)) {
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            MessageListPerfMonitor.LJII(holder.hashCode(), basicItemViewType, (int) (jCurrentTimeMillis2 - jCurrentTimeMillis), i);
            this.D.post(new Runnable() { // from class: X.0vea
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    LinearLayoutManager linearLayoutManager;
                    MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
                    if (MessageListPerfMonitor.LJFF(0) && (this.a.LLLLZLL().getLayoutManager() instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) this.a.LLLLZLL().getLayoutManager()) != null && linearLayoutManager.findLastVisibleItemPosition() == i) {
                        MessageListPerfMonitor.LJ(this.a.getItemCount(), jCurrentTimeMillis2, i, 0, null);
                    }
                }
            });
        }
    }

    public void LLILII(int i, int i2, Context context, AbstractC1859050yMu session) {
        HashMap<String, String> mapLJIIIIZZ;
        boolean z;
        int iLJJII;
        C1859020yMr c1859020yMr;
        int followStatus;
        int followerStatus;
        String strO2;
        String roleTag;
        String str;
        String strO22;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        int i3 = i;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3 && i2 != 4 && i2 != 5 && i2 != 11) {
                        return;
                    }
                } else if (PlatformAbility.LIZIZ.getLive().LIZLLL((FragmentActivity) context, session, new ALambdaS867S0100000_36(session, 534))) {
                    return;
                }
            }
            if (session.LJIIIIZZ() == null) {
                session.LJJJIL(new HashMap<>());
            }
            HashMap<String, String> mapLJIIIIZZ2 = session.LJIIIIZZ();
            if (mapLJIIIIZZ2 != null) {
                mapLJIIIIZZ2.put("position", String.valueOf(i3));
            }
            if ((i2 == 1 || i2 == 2) && (mapLJIIIIZZ = session.LJIIIIZZ()) != null) {
                mapLJIIIIZZ.put("enter_from", "message");
            }
            if (!(session instanceof C1858680yMJ) && !(session instanceof C1858690yMK) && (session.LJJ() != 20 || !C1838840xqJ.LIZIZ.LIZJ().LJIIL(session.LJIIZILJ()))) {
                z = true;
            } else {
                z = false;
            }
            if (i2 == 2 && (session instanceof ChatSession)) {
                z = false;
            } else if (i2 == 1) {
                boolean z2 = session instanceof ChatSession;
                if (!z2 && !(session instanceof GroupSession)) {
                    if (session instanceof AbstractC1859580yNl) {
                        C1859610yNo.LIZ(new C1859600yNn("", -1, i3, "", "", session.LJJII(), "notice", false, "0", (String) null, session.LJIILIIL(), session.LJIJJLI(), "click_message_tab", "", (Map) null, (String) null, 99328));
                    } else {
                        C1859610yNo.LIZ(new C1859600yNn("", -1, i3, "", "", session.LJJII(), "inner_message", false, "0", (String) null, session.LJIILIIL(), session.LJIJJLI(), "click_message_tab", "", (Map) null, (String) null, 99328));
                        if (session instanceof AbstractC1859570yNk) {
                            AbstractC1859570yNk abstractC1859570yNk = (AbstractC1859570yNk) session;
                            Integer numLJJJJZ = abstractC1859570yNk.LJJJJZ();
                            PlatformAbility.LIZIZ.getSocialNotice().LJJIIZ();
                            if (numLJJJJZ != null && numLJJJJZ.intValue() == 438) {
                                i3 = i3;
                                C1859610yNo.LIZ(new C1859600yNn((String) null, -1, i3, (String) null, (String) null, abstractC1859570yNk.LJJII(), "inspire", false, "0", (String) null, abstractC1859570yNk.LJIILIIL(), abstractC1859570yNk.LJIJJLI(), "click_message_tab", (String) null, (Map) null, (String) null, 115841));
                            }
                        }
                    }
                } else {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(session.LJIIZILJ());
                    if (conversationLJII != null && conversationLJII.isMute() && session.LJJII() > 0) {
                        iLJJII = 1;
                    } else {
                        iLJJII = session.LJJII();
                    }
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = LLLLZLL().findViewHolderForAdapterPosition(i3);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C1859020yMr) {
                        c1859020yMr = (C1859020yMr) viewHolderFindViewHolderForAdapterPosition;
                    } else {
                        c1859020yMr = null;
                    }
                    String str2 = "";
                    String str3 = "office";
                    if (session instanceof GroupSession) {
                        if (conversationLJII != null && ConversationExtKt.LLD(conversationLJII)) {
                            str = "fans_group";
                        } else {
                            str = "group";
                        }
                        String strLJL = ConversationExtKt.LJL(conversationLJII);
                        IMBaseSession iMBaseSession = (IMBaseSession) session;
                        String str4 = iMBaseSession.v;
                        if (strLJL == null || strLJL.length() == 0) {
                            str3 = "chat";
                        }
                        boolean zLLFF = ConversationExtKt.LLFF(conversationLJII);
                        int iLJIILIIL = iMBaseSession.LJIILIIL();
                        int iLJIJJLI = iMBaseSession.LJIJJLI();
                        if (c1859020yMr != null && (strO22 = c1859020yMr.o2()) != null) {
                            str2 = strO22;
                        }
                        C1859610yNo.LIZ(new C1859600yNn("", -1, i3, str, str4, iLJJII, str3, zLLFF, "0", (String) null, iLJIILIIL, iLJIJJLI, "click_message_tab", str2, (Map) null, "", 33792));
                    } else if (z2) {
                        ChatSession chatSession = (ChatSession) session;
                        String strValueOf = String.valueOf(C1754620veT.LJ(chatSession.LJIIZILJ()));
                        IMUser iMUserLJJLJLI = chatSession.LJJLJLI("NewSessionListAdapter");
                        if (iMUserLJJLJLI != null) {
                            followStatus = iMUserLJJLJLI.getFollowStatus();
                        } else {
                            followStatus = -1;
                        }
                        String strLJIIZILJ = chatSession.LJIIZILJ();
                        IMUser iMUserLJJLJLI2 = chatSession.LJJLJLI("NewSessionListAdapter");
                        if (iMUserLJJLJLI2 == null || (roleTag = iMUserLJJLJLI2.getRoleTag()) == null || roleTag.length() <= 0) {
                            str3 = "chat";
                        }
                        boolean zLLFF2 = ConversationExtKt.LLFF(conversationLJII);
                        IMUser iMUserLJJLJLI3 = chatSession.LJJLJLI("NewSessionListAdapter");
                        if (iMUserLJJLJLI3 != null) {
                            followerStatus = iMUserLJJLJLI3.getFollowerStatus();
                        } else {
                            followerStatus = 0;
                        }
                        String strValueOf2 = String.valueOf(followerStatus);
                        int iLJIILIIL2 = chatSession.LJIILIIL();
                        int iLJIJJLI2 = chatSession.LJIJJLI();
                        if (c1859020yMr != null && (strO2 = c1859020yMr.o2()) != null) {
                            str2 = strO2;
                        }
                        C1859610yNo.LIZ(new C1859600yNn(strValueOf, followStatus, i3, "private", strLJIIZILJ, iLJJII, str3, zLLFF2, strValueOf2, (String) null, iLJIILIIL2, iLJIJJLI2, "click_message_tab", str2, (Map) null, "", 33792));
                    }
                }
            }
            if (session instanceof ChatSession) {
                String strLJIIZILJ2 = session.LJIIZILJ();
                Intrinsics.checkNotNullExpressionValue(strLJIIZILJ2, "getSessionID(...)");
                Conversation conversationLIZIZ = C1754620veT.LIZ(strLJIIZILJ2).LIZIZ();
                Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
                ImSceneSayHelloHelper.LJIIL(conversationLIZIZ);
            }
            C0K8O c0k8o = session.p;
            if (c0k8o != null) {
                c0k8o.LIZ(context, session, i2, i3, null);
            }
            if (!z) {
                return;
            }
            session.LJJJJLL(0);
            session.LJJJJLI(0);
            return;
        }
        C1858930yMi.LIZ(context, i3, session.LJIIZILJ(), "doAction");
        C0K8O c0k8o2 = session.p;
        if (c0k8o2 == null) {
            return;
        }
        c0k8o2.LIZ(context, session, i2, i3, null);
    }
}
