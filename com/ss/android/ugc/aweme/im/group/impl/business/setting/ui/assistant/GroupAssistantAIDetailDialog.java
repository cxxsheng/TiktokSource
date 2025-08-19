package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import X.C0FF8;
import X.C0FXC;
import X.C0FXG;
import X.C1723450uqC;
import X.C394260FRd;
import X.C394270FRe;
import X.C394420FRt;
import X.C397460FbR;
import X.InterfaceC1710080uUd;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class GroupAssistantAIDetailDialog extends BaseBottomDialogFragment {
    public static final C394270FRe Companion = new Object() { // from class: X.0FRe
    };
    public IMUser aiAssistant;
    public ImAvatarImageView avatarView;
    public Conversation conversation;
    public TextView nameView;
    public InterfaceC1710080uUd observer;
    public final Map<String, String> secondPageMobParams;
    public ViewGroup skillInfoContainer;
    public TextView tvOpenAssistantOpt;
    public TextView tvOpenAutoTalk;
    public TextView tvOpenGreeting;
    public TextView tvOpenSummary;
    public GroupAIManageViewModel viewModel;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1889;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC1710080uUd interfaceC1710080uUd = this.observer;
        if (interfaceC1710080uUd != null) {
            C1723450uqC.LIZ().LJJI(interfaceC1710080uUd);
        }
    }

    public GroupAssistantAIDetailDialog() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "chat");
        linkedHashMap.put("enter_method", "click_group_ai_popup_btn");
        this.secondPageMobParams = linkedHashMap;
    }

    private final Job loadUserDetail() {
        return BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    private final void observeExtraFunc() {
        String conversationId;
        Conversation conversation = this.conversation;
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        AssistantAIChangeObserver assistantAIChangeObserver = new AssistantAIChangeObserver(conversationId, new ALambdaS996S0100000_8(this, 12), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a:group_assistant_summary_switch", "a:ai_w_msg", "a:ai_lead_spk"}));
        C1723450uqC.LIZ().LIZ(assistantAIChangeObserver);
        this.observer = assistantAIChangeObserver;
    }

    private final void observeViewModel() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        GroupAIManageViewModel groupAIManageViewModel = this.viewModel;
        if (groupAIManageViewModel != null && (mutableLiveData2 = groupAIManageViewModel.b) != null) {
            mutableLiveData2.observe(this, new C394260FRd(new ALambdaS892S0100000_8(this, 212)));
        }
        GroupAIManageViewModel groupAIManageViewModel2 = this.viewModel;
        if (groupAIManageViewModel2 != null && (mutableLiveData = groupAIManageViewModel2.c) != null) {
            mutableLiveData.observe(this, new C394260FRd(new ALambdaS892S0100000_8(this, 213)));
        }
    }

    public final void updateGrowthSwitchUI(TextView textView) {
        String string = null;
        if (C397460FbR.LIZLLL()) {
            if (textView != null) {
                Context context = getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f1140a0);
                }
                textView.setText(string);
                return;
            }
            return;
        }
        if (textView == null) {
            return;
        }
        Context context2 = getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f11409f);
        }
        textView.setText(string);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAssistantAIDetailDialog$loadUserDetail$1", f = "GroupAssistantAIDetailDialog.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAssistantAIDetailDialog$loadUserDetail$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupAssistantAIDetailDialog.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            GroupAssistantAIDetailDialog groupAssistantAIDetailDialog;
            IMUser.BotExtraInfo botExtraInfo;
            IMUser.SkillInfo skillInfo;
            List<IMUser.Skill> skills;
            boolean z;
            String strLJJLIIIJLLLLLLLZ;
            String nickName;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    groupAssistantAIDetailDialog = (GroupAssistantAIDetailDialog) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Bundle arguments = GroupAssistantAIDetailDialog.this.getArguments();
                if (arguments != null && (string = arguments.getString("uid")) != null) {
                    groupAssistantAIDetailDialog = GroupAssistantAIDetailDialog.this;
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = string;
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "GroupAssistantAIDetailDialog-loadUserDetail";
                    this.L$0 = groupAssistantAIDetailDialog;
                    this.label = 1;
                    obj = IMUserRepository.LJIJJLI(userRequestParam, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            IMUser iMUser = (IMUser) obj;
            if (iMUser == null) {
                return Unit.INSTANCE;
            }
            groupAssistantAIDetailDialog.aiAssistant = iMUser;
            GroupAssistantAIDetailDialog groupAssistantAIDetailDialog2 = GroupAssistantAIDetailDialog.this;
            ImFrescoHelper.LIZ(groupAssistantAIDetailDialog2.avatarView, C0FXC.LIZIZ(groupAssistantAIDetailDialog2.aiAssistant), "ImFrescoHelper.bindAvatar1");
            GroupAssistantAIDetailDialog groupAssistantAIDetailDialog3 = GroupAssistantAIDetailDialog.this;
            TextView textView = groupAssistantAIDetailDialog3.nameView;
            if (textView != null) {
                IMUser iMUser2 = groupAssistantAIDetailDialog3.aiAssistant;
                if (iMUser2 != null) {
                    nickName = iMUser2.getNickName();
                } else {
                    nickName = null;
                }
                textView.setText(nickName);
            }
            IMUser iMUser3 = GroupAssistantAIDetailDialog.this.aiAssistant;
            if (iMUser3 != null && (botExtraInfo = iMUser3.getBotExtraInfo()) != null && (skillInfo = botExtraInfo.getSkillInfo()) != null && (skills = skillInfo.getSkills()) != null) {
                GroupAssistantAIDetailDialog groupAssistantAIDetailDialog4 = GroupAssistantAIDetailDialog.this;
                ViewGroup viewGroup = groupAssistantAIDetailDialog4.skillInfoContainer;
                if (viewGroup == null) {
                    return Unit.INSTANCE;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : skills) {
                    List<Integer> filteredGroupTypes = ((IMUser.Skill) obj2).getFilteredGroupTypes();
                    if (filteredGroupTypes != null) {
                        Conversation conversation = groupAssistantAIDetailDialog4.conversation;
                        if (conversation != null) {
                            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
                        } else {
                            strLJJLIIIJLLLLLLLZ = null;
                        }
                        if (filteredGroupTypes.contains(Boxing.boxInt(IMExtKt.LJIIZILJ(-1, strLJJLIIIJLLLLLLLZ)))) {
                        }
                    }
                    arrayList.add(obj2);
                }
                GroupAssistantAIDetailDialog groupAssistantAIDetailDialog5 = GroupAssistantAIDetailDialog.this;
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    IMUser.Skill skill = (IMUser.Skill) next;
                    ViewGroup viewGroup2 = groupAssistantAIDetailDialog5.skillInfoContainer;
                    if (viewGroup2 != null) {
                        if (i2 != arrayList.size() - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        viewGroup2.addView(groupAssistantAIDetailDialog5.createSkillView(viewGroup, skill, z, groupAssistantAIDetailDialog5.conversation));
                    }
                    i2 = i3;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        View viewFindViewById;
        Serializable serializable;
        Conversation conversation;
        GroupAIManageViewModel groupAIManageViewModel;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Dialog dialog = getDialog();
        ImAvatarImageView imAvatarImageView = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.ehu);
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById != null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GroupAssistantAIDetailDialog initView sheetView = ");
            sb.append(viewFindViewById);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                bottomSheetBehaviorFrom.setFitToContents(true);
                bottomSheetBehaviorFrom.setState(3);
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("conversation");
        } else {
            serializable = null;
        }
        if (serializable instanceof Conversation) {
            conversation = (Conversation) serializable;
        } else {
            conversation = null;
        }
        this.conversation = conversation;
        Context context = getContext();
        if (context != null && (fragmentActivity = (FragmentActivity) C0FXG.LIZIZ(context, FragmentActivity.class)) != null) {
            groupAIManageViewModel = (GroupAIManageViewModel) ViewModelProviders.of(fragmentActivity).get(GroupAIManageViewModel.class);
        } else {
            groupAIManageViewModel = null;
        }
        this.viewModel = groupAIManageViewModel;
        observeViewModel();
        observeExtraFunc();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cjk);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS892S0100000_8(this, 211));
        }
        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sxi);
        if (maxHeightScrollView != null) {
            maxHeightScrollView.setMaxHeight((int) (ScreenUtils.getScreenHeight(getContext()) * 0.9d));
        }
        ImAvatarImageView imAvatarImageView2 = (ImAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.avatar_iv);
        if (imAvatarImageView2 != null) {
            imAvatarImageView2.LJIIL(15.0f, 4.5f, true);
            imAvatarImageView = imAvatarImageView2;
        }
        this.avatarView = imAvatarImageView;
        this.nameView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_name);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._6_res_0x7f0a0673);
        if (textView != null) {
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context2, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT;
            }
            textView.setTypeface(fontSync);
        }
        this.skillInfoContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yha);
        loadUserDetail();
        final Conversation conversation2 = this.conversation;
        new GroupBaseEvent<C394420FRt>(conversation2) { // from class: X.0FRt
            @Override // com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent
            public final GroupBaseEvent LJIIJJI() {
                return this;
            }
        }.report();
    }

    public final void updateSwitchUI(TextView textView, boolean z) {
        String string = null;
        if (z) {
            if (textView != null) {
                Context context = getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f1140a0);
                }
                textView.setText(string);
                return;
            }
            return;
        }
        if (textView == null) {
            return;
        }
        Context context2 = getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f11409f);
        }
        textView.setText(string);
    }

    private final Drawable getTintDrawable(int i, int i2, Context context) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable == null) {
            return null;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        return drawableMutate;
    }

    private final void setAssistantOptSwitch(Context context, TextView textView, Conversation conversation) {
        updateGrowthSwitchUI(textView);
        if (textView != null) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, getTintDrawable(R.drawable.im_group_ai_skill_switch_arrow, R.color.__res_0x7f0601f2, context), (Drawable) null);
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS231S0300000_8(context, this, conversation, 25));
        }
    }

    public final void initOpenSwitch(Context context, TextView textView, Integer num, Conversation conversation) {
        String conversationId;
        String conversationId2;
        String str = "";
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        if (num != null) {
            if (1 == num.intValue()) {
                this.tvOpenSummary = textView;
                if (conversation != null && (conversationId2 = conversation.getConversationId()) != null) {
                    str = conversationId2;
                }
                setCommonSwitch(context, textView, C397460FbR.LIZJ(str, "a:group_assistant_summary_switch"), conversation, new ALambdaS481S0200000_8(conversation, this, 71));
                return;
            }
            if (2 == num.intValue()) {
                this.tvOpenAssistantOpt = textView;
                setAssistantOptSwitch(context, textView, conversation);
            } else if (4 == num.intValue()) {
                this.tvOpenGreeting = textView;
                setCommonSwitch(context, textView, C397460FbR.LIZJ(conversationId, "a:ai_w_msg"), conversation, new ALambdaS481S0200000_8(conversation, this, 72));
            } else {
                if (3 != num.intValue()) {
                    return;
                }
                this.tvOpenAutoTalk = textView;
                setCommonSwitch(context, textView, C397460FbR.LIZJ(conversationId, "a:ai_lead_spk"), conversation, new ALambdaS481S0200000_8(conversation, this, 73));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View createSkillView(android.view.ViewGroup r5, com.ss.android.ugc.aweme.im.service.model.IMUser.Skill r6, boolean r7, com.bytedance.im.core.model.Conversation r8) throws java.lang.Throwable {
        /*
            r4 = this;
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            r1 = 2131564661(0x7f0d1875, float:1.8754814E38)
            r0 = 0
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r1, r5, r0)
            r0 = 2131398470(0x7f0a8f46, float:1.8417738E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L22
            java.lang.String r0 = r6.getTitle()
            r1.setText(r0)
        L22:
            r0 = 2131369754(0x7f0a1f1a, float:1.8359495E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L34
            java.lang.String r0 = r6.getDesc()
            r1.setText(r0)
        L34:
            r0 = 2131370910(0x7f0a239e, float:1.836184E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            if (r0 == 0) goto L40
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r0, r7)
        L40:
            r0 = 2131409691(0x7f0abb1b, float:1.8440497E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            com.ss.android.ugc.aweme.im.service.model.IMUser$SkillSwitch r0 = r6.getSkillSwitch()
            if (r0 == 0) goto L7f
            if (r8 == 0) goto L57
            java.lang.String r0 = r8.getConversationId()
            if (r0 != 0) goto L59
        L57:
            java.lang.String r0 = ""
        L59:
            boolean r0 = X.C397460FbR.LIZIZ(r0)
            if (r0 == 0) goto L7f
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.im.service.model.IMUser$SkillSwitch r0 = r6.getSkillSwitch()
            if (r0 == 0) goto L7d
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L76:
            r4.initOpenSwitch(r1, r2, r0, r8)
        L79:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            return r3
        L7d:
            r0 = 0
            goto L76
        L7f:
            if (r2 == 0) goto L79
            r0 = 4
            r2.setVisibility(r0)
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAssistantAIDetailDialog.createSkillView(android.view.ViewGroup, com.ss.android.ugc.aweme.im.service.model.IMUser$Skill, boolean, com.bytedance.im.core.model.Conversation):android.view.View");
    }

    private final void setCommonSwitch(Context context, TextView textView, boolean z, Conversation conversation, Function1<? super FragmentActivity, Unit> function1) {
        if (ConversationExtKt.LLILL(conversation)) {
            updateSwitchUI(textView, z);
            if (textView != null) {
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, getTintDrawable(R.drawable.im_group_ai_skill_switch_arrow, R.color.__res_0x7f0601f2, context), (Drawable) null);
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS481S0200000_8(context, (Context) function1, (Function1<? super FragmentActivity, Unit>) 74));
                return;
            }
            return;
        }
        if (z) {
            if (textView == null) {
                return;
            } else {
                textView.setVisibility(4);
            }
        } else {
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            textView.setText(context.getString(R.string.__res_0x7f11409f));
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
    }
}
