package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.AbstractC575740MbJ;
import X.C1748680vUt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Action;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Template;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseIMCustomerServiceContent extends EnterpriseIMBaseContent {

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("push_detail")
    public final String pushDetail;

    @SerializedName("templates")
    public final String templates;

    public final EnterpriseIMCustomerServiceContent copy(String str, String str2, String str3) {
        return new EnterpriseIMCustomerServiceContent(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterpriseIMCustomerServiceContent)) {
            return false;
        }
        EnterpriseIMCustomerServiceContent enterpriseIMCustomerServiceContent = (EnterpriseIMCustomerServiceContent) obj;
        return Intrinsics.areEqual(this.cardId, enterpriseIMCustomerServiceContent.cardId) && Intrinsics.areEqual(this.pushDetail, enterpriseIMCustomerServiceContent.pushDetail) && Intrinsics.areEqual(this.templates, enterpriseIMCustomerServiceContent.templates);
    }

    public int hashCode() {
        String str = this.cardId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pushDetail;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.templates;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseIMCustomerServiceContent(cardId=");
        sb.append(this.cardId);
        sb.append(", pushDetail=");
        sb.append(this.pushDetail);
        sb.append(", templates=");
        sb.append(this.templates);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final String getTemplates() {
        return this.templates;
    }

    public EnterpriseIMCustomerServiceContent() {
        this(null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        this.msgHint = this.pushDetail;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent
    public AbstractC575740MbJ fromIMContent() {
        List<Module> modules;
        String api;
        try {
            Type type = new TypeToken<List<? extends Template>>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent$fromIMContent$modules$type$1
            }.getType();
            GsonUtil.LIZ.getClass();
            Object objFromJson = GsonUtil.LIZJ().fromJson(this.templates, type);
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Template>");
            modules = ((Template) ((List) objFromJson).get(0)).getModules();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.ent56", "fimcon2", "java/lang/Exception", ProfileManager.VERSION);
            modules = null;
        }
        C1748680vUt c1748680vUt = new C1748680vUt(this.cardId, modules);
        List<Module> list = c1748680vUt.LIZIZ;
        if (list != null) {
            for (Module module : list) {
                if (module.getId() != null) {
                    Action action = module.getAction();
                    if (action != null) {
                        api = action.getApi();
                    } else {
                        api = null;
                    }
                    module.setApi(api);
                    module.flattenInnerModules();
                    c1748680vUt.LIZJ.put(module.getId(), module);
                }
            }
        }
        return c1748680vUt;
    }

    public EnterpriseIMCustomerServiceContent(String str, String str2, String str3) {
        this.cardId = str;
        this.pushDetail = str2;
        this.templates = str3;
    }
}
