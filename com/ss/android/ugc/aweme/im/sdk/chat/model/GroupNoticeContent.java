package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C01Z8;
import X.C0FQE;
import X.C0IFD;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1740710vI2;
import X.C559630LqQ;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupAutoRemoveExpiredVipTextSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class GroupNoticeContent extends BaseContent {
    public static final Companion Companion = new Companion();
    public static final String separator = ", ";
    public static final int spaceCount = ", ".length();

    @SerializedName("active_users")
    public List<? extends IMUser> activeUsers;

    @SerializedName("content_ext")
    public Map<String, String> contentExt;

    @SerializedName("group_create_type")
    public String groupCreateType = "0";
    public boolean hasShow;

    @SerializedName("android_filter_min_version")
    public final String minVersion;

    @SerializedName("notice_by_create_group")
    public boolean noticeByCreateGroup;

    @SerializedName("locale_resources")
    public List<NoticeTemplate> noticeTemplates;

    @SerializedName("passive_users")
    public List<? extends IMUser> passiveUsers;

    @SerializedName("remove_user_type")
    public int removeGroupMemberType;

    @SerializedName("template")
    public SystemContent.Key[] template;

    public static final int getSpaceCount() {
        return Companion.getSpaceCount();
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getSpaceCount$annotations() {
        }

        public final String getSeparator() {
            return GroupNoticeContent.separator;
        }

        public final int getSpaceCount() {
            return GroupNoticeContent.spaceCount;
        }
    }

    public final List<IMUser> getActiveUsers() {
        return this.activeUsers;
    }

    public final Map<String, String> getContentExt() {
        return this.contentExt;
    }

    public final String getGroupCreateType() {
        return this.groupCreateType;
    }

    public final boolean getHasShow() {
        return this.hasShow;
    }

    public final boolean getNoticeByCreateGroup() {
        return this.noticeByCreateGroup;
    }

    public final List<NoticeTemplate> getNoticeTemplates() {
        return this.noticeTemplates;
    }

    public final List<IMUser> getPassiveUsers() {
        return this.passiveUsers;
    }

    public final int getRemoveGroupMemberType() {
        return this.removeGroupMemberType;
    }

    public final SystemContent.Key[] getTemplate() {
        return this.template;
    }

    public final boolean isFirstInvite() {
        return this.noticeByCreateGroup;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return getNoticeText(null);
    }

    public final boolean isDefinedType() {
        if (this.type <= 100106) {
            return true;
        }
        return false;
    }

    public final long getMinVersion() {
        Long longOrNull;
        String str = this.minVersion;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    public final boolean isActive() {
        List<? extends IMUser> list;
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ == null || (list = this.activeUsers) == null) {
            return false;
        }
        return list.contains(IMUser.Companion.fromUser(userLIZIZ));
    }

    public final boolean isPassive() {
        List<? extends IMUser> list;
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ == null || (list = this.passiveUsers) == null) {
            return false;
        }
        return list.contains(IMUser.Companion.fromUser(userLIZIZ));
    }

    public final boolean isNormalOrder() {
        Object next;
        int iIndexOf$default;
        int iIndexOf$default2;
        boolean zAreEqual;
        if (isDefinedType()) {
            int i = this.type;
            if (i != 100101 && i != 100102) {
                return true;
            }
            return false;
        }
        boolean zLIZIZ = C0IFD.LIZIZ();
        List<NoticeTemplate> list = this.noticeTemplates;
        if (list == null) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                NoticeTemplate noticeTemplate = (NoticeTemplate) next;
                if (zLIZIZ) {
                    zAreEqual = Intrinsics.areEqual(noticeTemplate.getLanguage(), "zh-Hans");
                } else {
                    zAreEqual = Intrinsics.areEqual(noticeTemplate.getLanguage(), "en");
                }
                if (zAreEqual) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NoticeTemplate noticeTemplate2 = (NoticeTemplate) next;
        if (noticeTemplate2 == null) {
            return true;
        }
        String text = noticeTemplate2.getText();
        if (text != null) {
            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) text, "{0}", 0, false, 6, (Object) null);
        } else {
            iIndexOf$default = 0;
        }
        String text2 = noticeTemplate2.getText();
        if (text2 != null) {
            iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) text2, "{1}", 0, false, 6, (Object) null);
        } else {
            iIndexOf$default2 = 0;
        }
        if (iIndexOf$default <= iIndexOf$default2) {
            return true;
        }
        return false;
    }

    public final void setActiveUsers(List<? extends IMUser> list) {
        this.activeUsers = list;
    }

    public final void setContentExt(Map<String, String> map) {
        this.contentExt = map;
    }

    public final void setGroupCreateType(String str) {
        this.groupCreateType = str;
    }

    public final void setHasShow(boolean z) {
        this.hasShow = z;
    }

    public final void setNoticeByCreateGroup(boolean z) {
        this.noticeByCreateGroup = z;
    }

    public final void setNoticeTemplates(List<NoticeTemplate> list) {
        this.noticeTemplates = list;
    }

    public final void setPassiveUsers(List<? extends IMUser> list) {
        this.passiveUsers = list;
    }

    public final void setRemoveGroupMemberType(int i) {
        this.removeGroupMemberType = i;
    }

    public final void setTemplate(SystemContent.Key[] keyArr) {
        this.template = keyArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1 A[PHI: r4
      0x00e1: PHI (r4v1 boolean) = (r4v0 boolean), (r4v3 boolean) binds: [B:65:0x00dd, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getTemplateText(java.lang.String r13) throws android.content.res.Resources.NotFoundException {
        /*
            r12 = this;
            boolean r0 = X.C0IFD.LIZIZ()
            r6 = 0
            if (r0 == 0) goto Lcc
            java.util.Map<java.lang.String, java.lang.String> r1 = r12.contentExt
            if (r1 == 0) goto Le4
            java.lang.String r0 = "cur_user_replace"
            java.lang.Object r1 = r1.get(r0)
        L11:
            java.lang.String r0 = "1"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 1
            r9 = 0
            if (r1 == 0) goto Ldc
            boolean r0 = r12.isActive()
            if (r0 == 0) goto Ldc
            r4 = 1
        L22:
            boolean r0 = r12.isPassive()
            if (r0 == 0) goto Le1
        L28:
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.NoticeTemplate> r0 = r12.noticeTemplates
            if (r0 == 0) goto Lcc
            java.util.Iterator r3 = r0.iterator()
        L30:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ld9
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.im.sdk.chat.model.NoticeTemplate r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.NoticeTemplate) r0
            java.lang.String r1 = r0.getLanguage()
            java.lang.String r0 = "zh-Hans"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L30
        L49:
            com.ss.android.ugc.aweme.im.sdk.chat.model.NoticeTemplate r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.NoticeTemplate) r2
            if (r2 == 0) goto Lcc
            java.lang.String r6 = r2.getText()
            if (r6 == 0) goto Lcc
            java.lang.String r7 = "{0}"
            r2 = 2131837335(0x7f114197, float:1.9307862E38)
            if (r4 != 0) goto L8f
            int r1 = r12.type
            r0 = 100106(0x1870a, float:1.40278E-40)
            if (r1 == r0) goto L89
            r0 = 100111(0x1870f, float:1.40285E-40)
            if (r1 == r0) goto L89
            r0 = 100112(0x18710, float:1.40287E-40)
            if (r1 == r0) goto L89
            r0 = 100114(0x18712, float:1.4029E-40)
            if (r1 == r0) goto L89
            r0 = 100113(0x18711, float:1.40288E-40)
            if (r1 == r0) goto L89
            r0 = 100141(0x1872d, float:1.40327E-40)
            if (r1 == r0) goto L89
            r0 = 100142(0x1872e, float:1.40329E-40)
            if (r1 == r0) goto L89
            r0 = 100152(0x18738, float:1.40343E-40)
            if (r1 == r0) goto L89
            r0 = 100301(0x187cd, float:1.40552E-40)
            if (r1 != r0) goto Ld4
        L89:
            boolean r0 = r12.isActive()
            if (r0 == 0) goto Ld4
        L8f:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r8 = r0.getString(r2)
        L9b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            r10 = 4
            r11 = 0
            java.lang.String r6 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)
            if (r6 == 0) goto Lcc
            java.lang.String r7 = "{1}"
            if (r5 != 0) goto Lb7
            int r1 = r12.type
            r0 = 100140(0x1872c, float:1.40326E-40)
            if (r1 != r0) goto Lcf
            boolean r0 = r12.isPassive()
            if (r0 == 0) goto Lcf
        Lb7:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r8 = r0.getString(r2)
        Lc3:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)
            if (r0 != 0) goto Lce
        Lcc:
            java.lang.String r0 = ""
        Lce:
            return r0
        Lcf:
            java.lang.String r8 = r12.getPassiveText(r13, r9)
            goto Lc3
        Ld4:
            java.lang.String r8 = r12.getActiveText(r13, r9)
            goto L9b
        Ld9:
            r2 = r6
            goto L49
        Ldc:
            r4 = 0
            if (r1 == 0) goto Le1
            goto L22
        Le1:
            r5 = 0
            goto L28
        Le4:
            r1 = r6
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent.getTemplateText(java.lang.String):java.lang.String");
    }

    public final String getNoticeText(String str) throws Resources.NotFoundException {
        int i;
        String templateText;
        StringBuilder sb = new StringBuilder();
        int i2 = this.type;
        boolean z = true;
        boolean zBooleanValue = false;
        switch (i2) {
            case 100100:
                if (isActive()) {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11418c, getPassiveText(str, true)));
                    break;
                } else if (isPassive()) {
                    if (TextUtils.isEmpty(getPassiveText(str, true))) {
                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11418b, getActiveText(str, true), getPassiveText(str, true)));
                        break;
                    } else {
                        Context contextLIZJ = C1740710vI2.LIZJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(", ");
                        sb2.append(getPassiveText(str, true));
                        sb.append(contextLIZJ.getString(R.string.__res_0x7f11418b, getActiveText(str, true), StringBuilderCache.release(sb2)));
                        break;
                    }
                } else {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11418d, getActiveText(str, true), getPassiveText(str, true)));
                    break;
                }
            case 100101:
                if (isActive()) {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114190, getPassiveText(str, true)));
                    break;
                } else if (isPassive()) {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11418f, getActiveText(str, true)));
                    break;
                } else {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114191, getPassiveText(str, true), getActiveText(str, true)));
                    break;
                }
            case 100102:
                if (isActive()) {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141a6, getPassiveText(str, true)));
                    break;
                } else if (isPassive()) {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141a5, getActiveText(str, true)));
                    break;
                } else {
                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141a7, getPassiveText(str, true), getActiveText(str, true)));
                    break;
                }
            case 100103:
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141aa));
                z = false;
                break;
            case 100104:
                if (isActive()) {
                    parseRemoveNoticeHost(sb, this.removeGroupMemberType, str);
                } else if (isPassive()) {
                    parseRemoveNoticeGuest(sb, this.removeGroupMemberType, str);
                }
                z = false;
                break;
            case 100105:
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114199, getActiveText(str, true)));
                z = false;
                break;
            case 100106:
                sb.append(getTemplateText(str));
                z = false;
                break;
            default:
                switch (i2) {
                    case 100110:
                        if (isPassive()) {
                            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11418a));
                            break;
                        } else {
                            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114189, getPassiveText(str, false)));
                            break;
                        }
                    case 100111:
                    case 100112:
                    case 100113:
                    case 100114:
                        sb.append(getTemplateText(str));
                        break;
                    case 100115:
                        if (isActive()) {
                            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114194));
                            break;
                        } else {
                            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114193, getActiveText(str, false)));
                            break;
                        }
                    default:
                        switch (i2) {
                            case 100119:
                                if (isActive()) {
                                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141a3, getPassiveText(str, true)));
                                    break;
                                } else if (isPassive()) {
                                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141a2, getActiveText(str, true)));
                                    break;
                                } else {
                                    sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141a4, getActiveText(str, true), getPassiveText(str, true)));
                                    break;
                                }
                            case 100120:
                                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141b0));
                                break;
                            case 100121:
                                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114198));
                                break;
                            case 100122:
                                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143d1));
                                break;
                            case 100123:
                                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143d0));
                                break;
                            default:
                                switch (i2) {
                                    case 100127:
                                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1145e3));
                                        break;
                                    case 100131:
                                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11427a));
                                        break;
                                    case 100143:
                                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                                        Context contextLIZJ2 = C1740710vI2.LIZJ();
                                        if (ConversationExtKt.LLD(conversationLJII)) {
                                            i = R.string.__res_0x7f1141ac;
                                        } else {
                                            i = R.string.__res_0x7f1141ad;
                                        }
                                        sb.append(contextLIZJ2.getString(i));
                                        break;
                                    case 100147:
                                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114cda));
                                        break;
                                    case 100149:
                                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(str);
                                        if (conversationLJII2 == null || !ConversationExtKt.LLILL(conversationLJII2)) {
                                            z = false;
                                        }
                                        if (z) {
                                            Map<String, String> map = this.contentExt;
                                            if (map == null || (templateText = map.get("active_notice")) == null) {
                                                templateText = getTemplateText(str);
                                            }
                                        } else {
                                            Map<String, String> map2 = this.contentExt;
                                            if (map2 == null || (templateText = map2.get("passive_notice")) == null) {
                                                templateText = getTemplateText(str);
                                            }
                                        }
                                        sb.append(templateText);
                                        break;
                                    case 100300:
                                        sb.append(getTemplateText(str));
                                        break;
                                    case 100700:
                                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140ca));
                                        break;
                                    default:
                                        sb.append(getTemplateText(str));
                                        break;
                                }
                        }
                }
                z = false;
                break;
        }
        if (z) {
            try {
                Boolean groupNewMemberCanPullOldMsg = C01Z8.LIZIZ.LIZ.getGroupNewMemberCanPullOldMsg();
                Intrinsics.checkNotNullExpressionValue(groupNewMemberCanPullOldMsg, "getGroupNewMemberCanPullOldMsg(...)");
                zBooleanValue = groupNewMemberCanPullOldMsg.booleanValue();
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.gro38", "gnotte", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, zBooleanValue, zBooleanValue, 14);
            }
            if (zBooleanValue) {
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f111282));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getActiveText(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        User userLIZIZ = C0FQE.LIZIZ();
        List<? extends IMUser> list = this.activeUsers;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                IMUser iMUser = (IMUser) obj;
                if (!z || !Intrinsics.areEqual(iMUser.getUid(), userLIZIZ.getUid())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(C1729700v0H.LIZIZ((IMUser) it.next(), str));
                sb.append(separator);
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - spaceCount);
            sb.insert(0, " ");
            sb.append(" ");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getPassiveText(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        User userLIZIZ = C0FQE.LIZIZ();
        List<? extends IMUser> list = this.passiveUsers;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                IMUser iMUser = (IMUser) obj;
                if (!z || !Intrinsics.areEqual(iMUser.getUid(), userLIZIZ.getUid())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(C1729700v0H.LIZIZ((IMUser) it.next(), str));
                sb.append(separator);
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - spaceCount);
            sb.insert(0, " ");
            sb.append(" ");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void parseRemoveNoticeGuest(StringBuilder sb, int i, String str) {
        String string;
        if (i == 1) {
            String strLIZJ = ImGroupAutoRemoveExpiredVipTextSetting.LIZ().LIZJ();
            if (strLIZJ != null && strLIZJ.length() == 0) {
                strLIZJ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11488b);
            }
            sb.append(strLIZJ);
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && ConversationExtKt.LLILZ(conversationLJII)) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11488d);
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11488e);
        }
        Intrinsics.checkNotNull(string);
        sb.append(string);
    }

    private final void parseRemoveNoticeHost(StringBuilder sb, int i, String str) {
        if (i == 1) {
            String strLIZLLL = ImGroupAutoRemoveExpiredVipTextSetting.LIZ().LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            if (!TextUtils.isEmpty(strLIZLLL)) {
                String str2 = String.format(strLIZLLL, Arrays.copyOf(new Object[]{getPassiveText(str, true)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb.append(str2);
                return;
            }
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141a9, getPassiveText(str, true)));
            return;
        }
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141a8, getPassiveText(str, true)));
    }

    public final String wrapMsgHint(boolean z, boolean z2, String str, String str2) {
        if (this.type == 100141) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141ab, getNoticeText(str2));
            Intrinsics.checkNotNull(string);
            return string;
        }
        return StringsKt__StringsKt.trimStart((CharSequence) getNoticeText(str2)).toString();
    }
}
