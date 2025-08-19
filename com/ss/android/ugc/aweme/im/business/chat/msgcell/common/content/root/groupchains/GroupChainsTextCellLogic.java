package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C0MYS;
import X.C0XNL;
import X.C1704980uMP;
import X.C571860MOf;
import X.C581720Mkx;
import X.C817760Vvn;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChainsServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class GroupChainsTextCellLogic extends AbsCellLogic<GroupChainsTextState, GroupChainsTextCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty groupChainsServiceLogic$delegate;
    public final C1704980uMP<C571860MOf> param;
    public final C571860MOf splitData;

    public final C1704980uMP<C571860MOf> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C571860MOf getSplitData() {
        return this.splitData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final GroupChainsContent getContent() {
        return (GroupChainsContent) getSplitData().LIZIZ;
    }

    public final GroupChainsServiceLogic getGroupChainsServiceLogic() {
        return (GroupChainsServiceLogic) this.groupChainsServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChainsTextCellLogic.class, "groupChainsServiceLogic", "getGroupChainsServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupChainsServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextCellLogic$getFoldSpan$clickSpan$1] */
    private final CharSequence getFoldSpan() {
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        GroupChainsContent groupChainsContent = (GroupChainsContent) getSplitData().LIZIZ;
        if (groupChainsContent != null) {
            String sender = String.valueOf(getCurrentMessage().getSender());
            Intrinsics.checkNotNullParameter(sender, "sender");
            StringBuilder sb = new StringBuilder();
            String strLIZLLL = C581720Mkx.LIZLLL(groupChainsContent);
            String strLIZIZ = C581720Mkx.LIZIZ(groupChainsContent, true, sender, 0, 4);
            String strLIZJ = C581720Mkx.LIZJ(groupChainsContent);
            C581720Mkx.LIZ(sb, strLIZLLL, "\n\n");
            C581720Mkx.LIZ(sb, strLIZIZ, "\n\n");
            C581720Mkx.LIZ(sb, strLIZJ, "\n\n");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "$_FOLD_$", 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1140b8);
                Intrinsics.checkNotNull(strLJFF);
                SpannableString spannableString = new SpannableString(StringsKt__StringsJVMKt.replace$default(string, "$_FOLD_$", strLJFF, false, 4, (Object) null));
                if (isSelfMessage()) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = getTextColor(false);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f2);
                }
                final ?? r0 = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextCellLogic$getFoldSpan$clickSpan$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, GroupChainsTextCellLogic$getFoldSpan$clickSpan$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(GroupChainsTextCellLogic$getFoldSpan$clickSpan$1 groupChainsTextCellLogic$getFoldSpan$clickSpan$1, View view) {
                        String simpleName;
                        String uuid;
                        GroupChainsServiceLogic groupChainsServiceLogic = groupChainsTextCellLogic$getFoldSpan$clickSpan$1.a.getGroupChainsServiceLogic();
                        if (groupChainsServiceLogic != null && (uuid = groupChainsTextCellLogic$getFoldSpan$clickSpan$1.a.getCurrentMessage().getUuid()) != null && uuid.length() != 0) {
                            groupChainsServiceLogic.g.put(uuid, Boolean.FALSE);
                        }
                        GroupChainsTextCellLogic groupChainsTextCellLogic = groupChainsTextCellLogic$getFoldSpan$clickSpan$1.a;
                        groupChainsTextCellLogic.setState(new ALambdaS897S0100000_13(groupChainsTextCellLogic, 354));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(groupChainsTextCellLogic$getFoldSpan$clickSpan$1.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.gro68.GroupChainsTextCellLogic$getFoldSpan$clickSpan$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_groupchains_GroupChainsTextCellLogic$getFoldSpan$clickSpan$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, r0) { // from class: X.0MID
                    public final int a;
                    public final View.OnClickListener b;

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        this.b.onClick(widget);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(this.a);
                        ds.bgColor = 0;
                        ds.setUnderlineText(false);
                    }

                    {
                        Intrinsics.checkNotNullParameter(r0, "listener");
                        this.a = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                        this.b = r0;
                    }
                }, iIndexOf$default, (strLJFF.length() + iIndexOf$default) - 1, 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default, (strLJFF.length() + iIndexOf$default) - 1, 33);
                return spannableString;
            }
            return string;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() {
        /*
            r9 = this;
            r4 = r9
            com.bytedance.im.core.model.Message r2 = r4.getCurrentMessage()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r4.getSessionInfo()
            boolean r0 = r4.isSelfMessage()
            boolean r0 = X.C0MW7.LIZ(r2, r0, r1)
            int r6 = r4.getTextColor(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent r2 = r4.getContent()
            r5 = 0
            r7 = 0
            r3 = 1
            if (r2 == 0) goto L64
            com.bytedance.im.core.model.Conversation r0 = r4.getConversation()
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.getConversationId()
        L28:
            int r0 = r2.getSource()
            if (r0 != r3) goto L64
            java.lang.String r0 = r2.getSourceConvID()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L64
        L38:
            X.0MOf r0 = r4.getSplitData()
            T r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent) r1
            if (r1 == 0) goto L47
            r0 = -1
            java.lang.String r5 = X.C581720Mkx.LJ(r1, r0)
        L47:
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChainsServiceLogic r1 = r4.getGroupChainsServiceLogic()
            if (r1 == 0) goto L58
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent r0 = r4.getContent()
            boolean r0 = r1.LJIILLIIL(r0)
            if (r0 != r3) goto L58
            r7 = 1
        L58:
            kotlin.jvm.internal.ALambdaS3S0211000_13 r3 = new kotlin.jvm.internal.ALambdaS3S0211000_13
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r4.setState(r3)
            return
        L62:
            r1 = r5
            goto L28
        L64:
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChainsServiceLogic r2 = r4.getGroupChainsServiceLogic()
            if (r2 == 0) goto L84
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            java.lang.String r1 = r0.getUuid()
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r2.g
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L84
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L38
        L84:
            java.lang.CharSequence r5 = r4.getFoldSpan()
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.GroupChainsTextCellLogic.asyncUpdateState():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChainsTextCellLogic(C1704980uMP<C571860MOf> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.groupChainsServiceLogic$delegate = getInjectionAware().LJI(this, GroupChainsServiceLogic.class, null);
        this.splitData = (C571860MOf) param.LIZIZ;
    }

    private final int getTextColor(boolean z) {
        int i;
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(isSelfMessage());
        Context context = getContext();
        if (getCurrentMessage().isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else if (!isSelfMessage() && z) {
            i = c0mysLIZ.LJJIII;
        } else {
            i = c0mysLIZ.LIZLLL;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }
}
