package com.ss.android.ugc.aweme.im.business.assistenthelper.fragment;

import X.C1431005c9;
import X.C559630LqQ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS33S0300000_34;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.assistenthelper.fragment.SmartAssistantDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SmartAssistantDialogFragment extends ImHintDialogFragment {
    public static final C1431005c9 Companion = new Object() { // from class: X.05c9
    };
    public DuxImageView ivClose;
    public RecyclerView recyclerView;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/assistenthelper/fragment/SmartAssistantDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SmartAssistantDialogFragment";
    }

    private final void limitHeight() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05c8
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                RecyclerView recyclerView2 = this.a.recyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                int height = recyclerView2.getHeight();
                if (height > 0) {
                    int screenHeight = (int) (UIUtils.getScreenHeight(this.a.getContext()) * 0.6f);
                    float fDip2Px = UIUtils.dip2Px(this.a.getContext(), 290.0f);
                    if (height > screenHeight) {
                        recyclerView2.getLayoutParams().height = screenHeight;
                        recyclerView2.requestLayout();
                    } else if (height < fDip2Px) {
                        recyclerView2.getLayoutParams().height = (int) fDip2Px;
                        recyclerView2.requestLayout();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(recyclerView2.getViewTreeObserver(), this);
                }
            }
        });
    }

    @JvmStatic
    public static final SmartAssistantDialogFragment newInstance(EnterParams enterParams) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", enterParams);
        SmartAssistantDialogFragment smartAssistantDialogFragment = new SmartAssistantDialogFragment();
        smartAssistantDialogFragment.setArguments(bundle);
        return smartAssistantDialogFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        final EnterParams enterParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        DuxImageView duxImageView = null;
        if (arguments != null) {
            enterParams = (EnterParams) arguments.getParcelable("params");
        } else {
            enterParams = null;
        }
        Context context = getContext();
        if (enterParams != null && context != null) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            final FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            final List<SuggestMsg> list = enterParams.d;
            final ALambdaS507S0200000_34 aLambdaS507S0200000_34 = new ALambdaS507S0200000_34(enterParams, this, 10);
            recyclerView2.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(parentFragmentManager, list, enterParams, aLambdaS507S0200000_34) { // from class: X.0uUQ
                public final FragmentManager a;
                public final List<SuggestMsg> b;
                public final SmartAssistantDialogFragment.EnterParams c;
                public final Function1<SuggestMsg, Unit> d;
                public final int e;
                public final int f;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.b.size() + 1;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemViewType(int i) {
                    if (i == 0) {
                        return this.e;
                    }
                    return this.f;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i == this.e) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a52, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return new C1242304mo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
                    }
                    SmartAssistantDialogFragment.EnterParams enterParams2 = this.c;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a50, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    return new C1709940uUP(enterParams2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.d);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    String string;
                    String str;
                    String str2;
                    Long lValueOf;
                    String str3;
                    String str4;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof C1709940uUP) {
                        C1709940uUP c1709940uUP = (C1709940uUP) holder;
                        SuggestMsg suggestMsg = this.b.get(i - 1);
                        c1709940uUP.getClass();
                        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
                        ComponentInfo componentInfo = suggestMsg.component_info;
                        if (componentInfo != null && (str4 = componentInfo.content) != null && str4.length() != 0) {
                            String string2 = c1709940uUP.itemView.getContext().getString(R.string.__res_0x7f114b14);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(suggestMsg.content);
                            sb.append(string2);
                            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                            new C1717200ug7(componentInfo);
                            Context context2 = c1709940uUP.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            C838250Wnk c838250WnkLIZJ = C1717200ug7.LIZJ(context2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c838250WnkLIZJ, suggestMsg.content.length(), spannableString.length(), 33);
                            c1709940uUP.c.setText(spannableString);
                            DuxTextView titleTv = c1709940uUP.c;
                            Intrinsics.checkNotNullExpressionValue(titleTv, "titleTv");
                            String content = suggestMsg.content;
                            Intrinsics.checkNotNullExpressionValue(content, "content");
                            C838290Wno.LIZ(titleTv, content, string2, c838250WnkLIZJ);
                        } else {
                            c1709940uUP.c.setText(suggestMsg.content);
                        }
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("from_user_id", C0FQE.LIZ());
                        Long l = suggestMsg.id;
                        if (l != null) {
                            string = l.toString();
                        } else {
                            string = null;
                        }
                        pairArr[1] = TuplesKt.to("content_id", string);
                        C1866710yZG.LJFF("chat_smart_assistant_acb_content_show", MapsKt__MapsKt.mapOf(pairArr));
                        SmartAssistantDialogFragment.EnterParams enterParams2 = c1709940uUP.a;
                        if (enterParams2 != null) {
                            str = enterParams2.c;
                        } else {
                            str = null;
                        }
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        SmartAssistantDialogFragment.EnterParams enterParams3 = c1709940uUP.a;
                        if (enterParams3 != null) {
                            str2 = enterParams3.a;
                        } else {
                            str2 = null;
                        }
                        Conversation conversationLJII = c20433414qfLIZ.LJII(str2);
                        if (conversationLJII != null) {
                            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
                        } else {
                            lValueOf = null;
                        }
                        C1713370uZw.LJ(str, lValueOf, suggestMsg, null, "full");
                        DuxTextView titleTv2 = c1709940uUP.c;
                        Intrinsics.checkNotNullExpressionValue(titleTv2, "titleTv");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(titleTv2, new ACListenerS33S0300000_34(titleTv2, c1709940uUP, suggestMsg, 2));
                        if (TiktokSkinHelper.isNightMode()) {
                            str3 = suggestMsg.panel_icon_dark;
                        } else {
                            str3 = suggestMsg.panel_icon_light;
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(c1709940uUP.d);
                        c555440Ljf.LIZ("SmartAssistantDialog");
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LIZLLL = str3;
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(parentFragmentManager, "fragmentManager");
                    Intrinsics.checkNotNullParameter(list, "suggestMsgList");
                    Intrinsics.checkNotNullParameter(aLambdaS507S0200000_34, "itemClickListener");
                    this.a = parentFragmentManager;
                    this.b = list;
                    this.c = enterParams;
                    this.d = aLambdaS507S0200000_34;
                    this.e = 1;
                    this.f = 2;
                }
            });
            DuxImageView duxImageView2 = this.ivClose;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            } else {
                duxImageView = duxImageView2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 611));
            limitHeight();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params=");
        sb.append(enterParams);
        sb.append(", context=");
        sb.append(context);
        C559630LqQ.LJI(new NullPointerException(StringBuilderCache.release(sb)), false, false, 14);
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c77, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getRootView(), R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.ivClose = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getRootView(), R.id.wqp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* loaded from: classes2.dex */
    public static final class EnterParams implements Parcelable {
        public static final Parcelable.Creator<EnterParams> CREATOR = new Parcelable.Creator<EnterParams>() { // from class: X.0Ffy
            @Override // android.os.Parcelable.Creator
            public final SmartAssistantDialogFragment.EnterParams[] newArray(int i) {
                return new SmartAssistantDialogFragment.EnterParams[i];
            }

            @Override // android.os.Parcelable.Creator
            public final SmartAssistantDialogFragment.EnterParams createFromParcel(Parcel parcel) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(SmartAssistantDialogFragment.EnterParams.class.getClassLoader()));
                }
                if (parcel.readInt() == 0) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(parcel.readLong());
                }
                return new SmartAssistantDialogFragment.EnterParams(string, lValueOf, string2, string3, arrayList);
            }
        };
        public final String a;
        public final String b;
        public final String c;
        public final List<SuggestMsg> d;
        public final Long e;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EnterParams)) {
                return false;
            }
            EnterParams enterParams = (EnterParams) obj;
            return Intrinsics.areEqual(this.a, enterParams.a) && Intrinsics.areEqual(this.b, enterParams.b) && Intrinsics.areEqual(this.c, enterParams.c) && Intrinsics.areEqual(this.d, enterParams.d) && Intrinsics.areEqual(this.e, enterParams.e);
        }

        public final int hashCode() {
            int iHashCode = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
            Long l = this.e;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnterParams(conversationId=");
            sb.append(this.a);
            sb.append(", curUid=");
            sb.append(this.b);
            sb.append(", targetUid=");
            sb.append(this.c);
            sb.append(", suggestMsgList=");
            sb.append(this.d);
            sb.append(", recommendId=");
            sb.append(this.e);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.a);
            dest.writeString(this.b);
            dest.writeString(this.c);
            List<SuggestMsg> list = this.d;
            dest.writeInt(list.size());
            Iterator<SuggestMsg> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
            Long l = this.e;
            if (l == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeLong(l.longValue());
            }
        }

        public EnterParams(String conversationId, Long l, String curUid, String targetUid, List suggestMsgList) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(curUid, "curUid");
            Intrinsics.checkNotNullParameter(targetUid, "targetUid");
            Intrinsics.checkNotNullParameter(suggestMsgList, "suggestMsgList");
            this.a = conversationId;
            this.b = curUid;
            this.c = targetUid;
            this.d = suggestMsgList;
            this.e = l;
        }
    }
}
