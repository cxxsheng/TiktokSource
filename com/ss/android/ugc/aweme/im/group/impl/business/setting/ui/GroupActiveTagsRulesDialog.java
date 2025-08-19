package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0FX5;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754620veT;
import X.C1755170vfM;
import X.C1846880y3H;
import X.C1865790yXm;
import X.C20433414qf;
import X.C398880Fdj;
import X.InterfaceC398910Fdm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS9S0300000_8;
import Y.AComparatorS62S0000000_8;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupActiveTagNewSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatBlockWrapper;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupActiveTagsRulesDialog extends BottomSheetDialogFragment {
    public static final C0FX5 Companion = new C0FX5();
    public GroupChatBlockWrapper blockManager;
    public String conversationId;
    public DuxTextView leftTv;
    public View rootView;
    public DuxTextView rulesTv;

    /* renamed from: switch, reason: not valid java name */
    public SwitchCompat f42switch;
    public ViewGroup switchLayout;

    @JvmStatic
    public static final void open(Context context, String str, String str2, String str3) {
        Companion.getClass();
        C0FX5.LIZ(context, str, str2);
    }

    private final void initParams() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("conversation_id")) == null) {
            string = "";
        }
        this.conversationId = string;
    }

    private final void initBlock() {
        String string;
        C398880Fdj c398880Fdj = new C398880Fdj();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        FragmentActivity activity = ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846880y3H.LIZ);
        Intrinsics.checkNotNullParameter(activity, "activity");
        c398880Fdj.LIZ = activity;
        String convID = this.conversationId;
        if (convID == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            convID = null;
        }
        Intrinsics.checkNotNullParameter(convID, "convID");
        c398880Fdj.LIZJ = convID;
        c398880Fdj.LJ = new C1755170vfM();
        c398880Fdj.LIZLLL = new InterfaceC398910Fdm<C1755170vfM>() { // from class: X.0Fdg
            @Override // X.InterfaceC398910Fdm
            public final void LIZ(C1755170vfM rootBlock) {
                List<C398860Fdh> listLIZ;
                List<C398860Fdh> listSortedWith;
                Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
                C1755200vfP c1755200vfPLJJJI = rootBlock.LJJJI();
                C1755200vfP.LJJJI(c1755200vfPLJJJI, new AbstractC1755130vfI<C0FX2>(new C0FQ7(null, null, 0, 63)) { // from class: X.0FX2
                    @Override // X.AbstractC1755130vfI
                    public final int LJJIJIIJIL() {
                        return R.layout.__res_0x7f0d169d;
                    }

                    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // X.AbstractC1755130vfI
                    public final void LJJIIZI() throws NumberFormatException {
                        String str;
                        String nickname;
                        long j;
                        String actualActiveTag;
                        Member member;
                        List<String> urlList;
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.avatar);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.osw);
                        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.vn);
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
                        C555440Ljf c555440Ljf = new C555440Ljf(imageView);
                        UrlModel avatarThumb = C0FQE.LIZIZ().getAvatarThumb();
                        String string2 = null;
                        if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null) {
                            str = urlList.get(0);
                        } else {
                            str = null;
                        }
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LIZLLL = str;
                        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
                        c555440Ljf.LIZ("cause_GroupMemberWithActiveBlock");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                        if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                            nickname = member.getAlias();
                        } else {
                            nickname = null;
                        }
                        String str2 = "";
                        if ((nickname == null || TextUtils.isEmpty(nickname)) && (nickname = C0FQE.LIZIZ().getNickname()) == null) {
                            nickname = "";
                        }
                        textView.setText(nickname);
                        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                        String str3 = this.f3733t;
                        String uid = C0FQE.LIZIZ().getUid();
                        if (uid != null) {
                            j = Long.parseLong(uid);
                        } else {
                            j = 0;
                        }
                        C0FQE.LIZIZ().getSecUid();
                        IMMember iMMemberLJI = GroupMemberManager.LJI(j, str3, "GroupMemberWithActiveBlock");
                        if (iMMemberLJI != null) {
                            actualActiveTag = iMMemberLJI.getActualActiveTag(conversationLJII);
                        } else {
                            actualActiveTag = null;
                        }
                        dmtTextView.setText(actualActiveTag);
                        CharSequence text = dmtTextView.getText();
                        if (text == null || text.length() == 0) {
                            dmtTextView.setVisibility(8);
                        }
                        String strLJ = LJIILLIIL().LJ("enter_from");
                        if (strLJ != null) {
                            str2 = strLJ;
                        }
                        String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
                        String cid = this.f3733t;
                        CharSequence text2 = dmtTextView.getText();
                        if (text2 != null) {
                            string2 = text2.toString();
                        }
                        String level = C0FX4.LIZ(string2);
                        String str4 = C1848800y6N.LIZ;
                        Intrinsics.checkNotNullParameter(cid, "cid");
                        Intrinsics.checkNotNullParameter(level, "level");
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJJIFFI("group_category", strLJJJI);
                        c1849320y7D.LJJIFFI("enter_from", str2);
                        c1849320y7D.LJJIFFI("conversation_id", cid);
                        c1849320y7D.LJJIFFI("activeness_level", level);
                        C1866710yZG.LJFF("click_group_activeness_level", c1849320y7D.builder());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemData);
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                    }
                });
                C1755220vfR.LIZ(c1755200vfPLJJJI, "我的标签", true);
                C1755200vfP c1755200vfPLJJJI2 = rootBlock.LJJJI();
                C375730EhU c375730EhULIZ = C1730320v1H.LIZ();
                if (c375730EhULIZ != null && (listLIZ = c375730EhULIZ.LIZ()) != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZ, new AComparatorS62S0000000_8(32))) != null) {
                    for (C398860Fdh c398860Fdh : listSortedWith) {
                        String strLIZLLL = c398860Fdh.LIZLLL();
                        if (strLIZLLL != null && strLIZLLL.length() != 0) {
                            C1755200vfP.LJJJI(c1755200vfPLJJJI2, new CommonSettingTextBlock<C393640FOt>(new C0FQ7(c398860Fdh.LIZLLL(), c398860Fdh.LIZIZ(), 0, 58)) { // from class: X.0FOt
                                @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                                public final void LJJIZ() {
                                }

                                @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    super.onStateChanged(lifecycleOwner, event);
                                }

                                @Override // X.AbstractC1755130vfI
                                public final void LJJIIZ() {
                                    Context context = LJJI();
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
                                }

                                @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                                public final void LJJIIZI() {
                                    super.LJJIIZI();
                                    DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                                    if (duxTextViewLJJIJLIJ != null) {
                                        duxTextViewLJJIJLIJ.setText(this.s.LIZ);
                                    }
                                    DuxTextView duxTextViewLJJIL = LJJIL();
                                    if (duxTextViewLJJIL != null) {
                                        duxTextViewLJJIL.setText(this.s.LIZJ);
                                    }
                                    DuxTextView duxTextViewLJJIL2 = LJJIL();
                                    if (duxTextViewLJJIL2 != null) {
                                        duxTextViewLJJIL2.setVisibility(0);
                                    }
                                    ImageView imageView = (ImageView) this.y.getValue();
                                    if (imageView != null) {
                                        imageView.setVisibility(8);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(data);
                                    Intrinsics.checkNotNullParameter(data, "data");
                                }
                            });
                        }
                    }
                } else {
                    CommonSettingTextBlock<C393640FOt> commonSettingTextBlock = new CommonSettingTextBlock<C393640FOt>(new C0FQ7("近 30 天内发言超过 7 天", "活跃", 0, 58)) { // from class: X.0FOt
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AbstractC1755130vfI
                        public final void LJJIIZ() {
                            Context context = LJJI();
                            Intrinsics.checkNotNullParameter(context, "context");
                            LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                            if (duxTextViewLJJIJLIJ != null) {
                                duxTextViewLJJIJLIJ.setText(this.s.LIZ);
                            }
                            DuxTextView duxTextViewLJJIL = LJJIL();
                            if (duxTextViewLJJIL != null) {
                                duxTextViewLJJIL.setText(this.s.LIZJ);
                            }
                            DuxTextView duxTextViewLJJIL2 = LJJIL();
                            if (duxTextViewLJJIL2 != null) {
                                duxTextViewLJJIL2.setVisibility(0);
                            }
                            ImageView imageView = (ImageView) this.y.getValue();
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(data);
                            Intrinsics.checkNotNullParameter(data, "data");
                        }
                    };
                    CommonSettingTextBlock<C393640FOt> commonSettingTextBlock2 = new CommonSettingTextBlock<C393640FOt>(new C0FQ7("近 30 天内发言超过 3 天", "冒泡", 0, 58)) { // from class: X.0FOt
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AbstractC1755130vfI
                        public final void LJJIIZ() {
                            Context context = LJJI();
                            Intrinsics.checkNotNullParameter(context, "context");
                            LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                            if (duxTextViewLJJIJLIJ != null) {
                                duxTextViewLJJIJLIJ.setText(this.s.LIZ);
                            }
                            DuxTextView duxTextViewLJJIL = LJJIL();
                            if (duxTextViewLJJIL != null) {
                                duxTextViewLJJIL.setText(this.s.LIZJ);
                            }
                            DuxTextView duxTextViewLJJIL2 = LJJIL();
                            if (duxTextViewLJJIL2 != null) {
                                duxTextViewLJJIL2.setVisibility(0);
                            }
                            ImageView imageView = (ImageView) this.y.getValue();
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(data);
                            Intrinsics.checkNotNullParameter(data, "data");
                        }
                    };
                    CommonSettingTextBlock<C393640FOt> commonSettingTextBlock3 = new CommonSettingTextBlock<C393640FOt>(new C0FQ7("近 30 天内发言低于 3 天", "低调", 0, 58)) { // from class: X.0FOt
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AbstractC1755130vfI
                        public final void LJJIIZ() {
                            Context context = LJJI();
                            Intrinsics.checkNotNullParameter(context, "context");
                            LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                            if (duxTextViewLJJIJLIJ != null) {
                                duxTextViewLJJIJLIJ.setText(this.s.LIZ);
                            }
                            DuxTextView duxTextViewLJJIL = LJJIL();
                            if (duxTextViewLJJIL != null) {
                                duxTextViewLJJIL.setText(this.s.LIZJ);
                            }
                            DuxTextView duxTextViewLJJIL2 = LJJIL();
                            if (duxTextViewLJJIL2 != null) {
                                duxTextViewLJJIL2.setVisibility(0);
                            }
                            ImageView imageView = (ImageView) this.y.getValue();
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(data);
                            Intrinsics.checkNotNullParameter(data, "data");
                        }
                    };
                    C1755200vfP.LJJJI(c1755200vfPLJJJI2, commonSettingTextBlock);
                    C1755200vfP.LJJJI(c1755200vfPLJJJI2, commonSettingTextBlock2);
                    C1755200vfP.LJJJI(c1755200vfPLJJJI2, commonSettingTextBlock3);
                }
                List<Block<?>> list = c1755200vfPLJJJI2.s;
                if (list == null || ((ArrayList) list).isEmpty()) {
                    CommonSettingTextBlock<C393640FOt> commonSettingTextBlock4 = new CommonSettingTextBlock<C393640FOt>(new C0FQ7("近 30 天内发言超过 7 天", "活跃", 0, 58)) { // from class: X.0FOt
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AbstractC1755130vfI
                        public final void LJJIIZ() {
                            Context context = LJJI();
                            Intrinsics.checkNotNullParameter(context, "context");
                            LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                            if (duxTextViewLJJIJLIJ != null) {
                                duxTextViewLJJIJLIJ.setText(this.s.LIZ);
                            }
                            DuxTextView duxTextViewLJJIL = LJJIL();
                            if (duxTextViewLJJIL != null) {
                                duxTextViewLJJIL.setText(this.s.LIZJ);
                            }
                            DuxTextView duxTextViewLJJIL2 = LJJIL();
                            if (duxTextViewLJJIL2 != null) {
                                duxTextViewLJJIL2.setVisibility(0);
                            }
                            ImageView imageView = (ImageView) this.y.getValue();
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(data);
                            Intrinsics.checkNotNullParameter(data, "data");
                        }
                    };
                    CommonSettingTextBlock<C393640FOt> commonSettingTextBlock5 = new CommonSettingTextBlock<C393640FOt>(new C0FQ7("近 30 天内发言超过 3 天", "冒泡", 0, 58)) { // from class: X.0FOt
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AbstractC1755130vfI
                        public final void LJJIIZ() {
                            Context context = LJJI();
                            Intrinsics.checkNotNullParameter(context, "context");
                            LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                            if (duxTextViewLJJIJLIJ != null) {
                                duxTextViewLJJIJLIJ.setText(this.s.LIZ);
                            }
                            DuxTextView duxTextViewLJJIL = LJJIL();
                            if (duxTextViewLJJIL != null) {
                                duxTextViewLJJIL.setText(this.s.LIZJ);
                            }
                            DuxTextView duxTextViewLJJIL2 = LJJIL();
                            if (duxTextViewLJJIL2 != null) {
                                duxTextViewLJJIL2.setVisibility(0);
                            }
                            ImageView imageView = (ImageView) this.y.getValue();
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(data);
                            Intrinsics.checkNotNullParameter(data, "data");
                        }
                    };
                    CommonSettingTextBlock<C393640FOt> commonSettingTextBlock6 = new CommonSettingTextBlock<C393640FOt>(new C0FQ7("近 30 天内发言低于 3 天", "低调", 0, 58)) { // from class: X.0FOt
                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                        public final void LJJIZ() {
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // X.AbstractC1755130vfI
                        public final void LJJIIZ() {
                            Context context = LJJI();
                            Intrinsics.checkNotNullParameter(context, "context");
                            LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                        public final void LJJIIZI() {
                            super.LJJIIZI();
                            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
                            if (duxTextViewLJJIJLIJ != null) {
                                duxTextViewLJJIJLIJ.setText(this.s.LIZ);
                            }
                            DuxTextView duxTextViewLJJIL = LJJIL();
                            if (duxTextViewLJJIL != null) {
                                duxTextViewLJJIL.setText(this.s.LIZJ);
                            }
                            DuxTextView duxTextViewLJJIL2 = LJJIL();
                            if (duxTextViewLJJIL2 != null) {
                                duxTextViewLJJIL2.setVisibility(0);
                            }
                            ImageView imageView = (ImageView) this.y.getValue();
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(data);
                            Intrinsics.checkNotNullParameter(data, "data");
                        }
                    };
                    C1755200vfP.LJJJI(c1755200vfPLJJJI2, commonSettingTextBlock4);
                    C1755200vfP.LJJJI(c1755200vfPLJJJI2, commonSettingTextBlock5);
                    C1755200vfP.LJJJI(c1755200vfPLJJJI2, commonSettingTextBlock6);
                }
                C1755220vfR.LIZ(c1755200vfPLJJJI2, "标签规则", true);
            }
        };
        c398880Fdj.LIZJ(GroupChatBlockWrapper.FROM.PROFILE);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        c398880Fdj.LIZIZ("enter_from", string);
        this.blockManager = c398880Fdj.LIZ();
    }

    private final void initView() {
        View viewLIZIZ;
        View view = this.rootView;
        ViewGroup viewGroup = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k89);
        if (viewGroup2 != null) {
            GroupChatBlockWrapper groupChatBlockWrapper = this.blockManager;
            if (groupChatBlockWrapper != null) {
                viewLIZIZ = groupChatBlockWrapper.LIZIZ(viewGroup2);
            } else {
                viewLIZIZ = null;
            }
            viewGroup2.addView(viewLIZIZ, 0);
        }
        if (C1865790yXm.LJIILJJIL()) {
            View view2 = this.rootView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k8__res_0x7f0a4c13);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Context context = getContext();
                if (context == null) {
                    context = C1740710vI2.LIZJ();
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ContextCompat.getDrawable(context, R.drawable.im_bg_select_active_tag_night));
            }
        } else {
            View view3 = this.rootView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.k8__res_0x7f0a4c13);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                Context context2 = getContext();
                if (context2 == null) {
                    context2 = C1740710vI2.LIZJ();
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(ContextCompat.getDrawable(context2, R.drawable.im_bg_select_active_tag));
            }
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String str = this.conversationId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(str);
        String str2 = this.conversationId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str2 = null;
        }
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str2);
        DuxTextView duxTextView = this.rulesTv;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulesTv");
            duxTextView = null;
        }
        duxTextView.setText(getResources().getString(R.string.__res_0x7f113ae2, Integer.valueOf(ImGroupActiveTagNewSetting.LIZJ)));
        if (ConversationExtKt.LLILL(conversationLJII)) {
            ViewGroup viewGroup3 = this.switchLayout;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("switchLayout");
                viewGroup3 = null;
            }
            viewGroup3.setVisibility(0);
            DuxTextView duxTextView2 = this.leftTv;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftTv");
                duxTextView2 = null;
            }
            duxTextView2.setText(getResources().getString(R.string.__res_0x7f114acb));
            SwitchCompat switchCompat = this.f42switch;
            if (switchCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("switch");
                switchCompat = null;
            }
            switchCompat.setChecked(ConversationExtKt.LIZLLL(conversationLJII));
            ViewGroup viewGroup4 = this.switchLayout;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("switchLayout");
            } else {
                viewGroup = viewGroup4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS9S0300000_8(this, conversationLJII, conversationModelImplLIZ, 4));
        }
    }

    /* loaded from: classes23.dex */
    public static class InnerDialog extends BaseBottomShareDialog {
        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        @Deprecated(message = "不走这里")
        public int getContentResId() {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(Context context) {
            super(context, R.style.__res_0x7f1208c9);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            Window window = getWindow();
            if (window != null) {
                int screenHeight = UIUtils.getScreenHeight(window.getContext());
                if (screenHeight == 0) {
                    screenHeight = -1;
                }
                window.setLayout(-1, screenHeight);
                window.setGravity(80);
                WindowManager.LayoutParams attributes = window.getAttributes();
                window.getAttributes().gravity = 80;
                window.setAttributes(attributes);
                setBottomSheetView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu));
                View bottomSheetView = getBottomSheetView();
                if (bottomSheetView != null) {
                    bottomSheetView.setBackgroundDrawable(new ColorDrawable(0));
                }
                setCanceledOnTouchOutside(true);
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.v9__res_0x7f0a9185);
                if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS40S0100000_2(this, 2599));
                }
            }
            BottomSheetBehavior.from(getBottomSheetView()).setPeekHeight(UIUtils.getScreenHeight(getContext()));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new InnerDialog(contextRequireContext);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initParams();
        initBlock();
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846880y3H.LIZ)), R.layout.__res_0x7f0d1772, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wls);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.rulesTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0o__res_0x7f0aadcd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.leftTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zpa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f42switch = (SwitchCompat) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.switchLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view4;
    }
}
