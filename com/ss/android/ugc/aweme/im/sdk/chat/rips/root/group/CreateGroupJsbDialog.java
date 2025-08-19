package com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group;

import X.C0FQE;
import X.C0G0D;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1834980xk5;
import X.C1835000xk7;
import X.InterfaceC1834970xk4;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.exview.ImImageView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class CreateGroupJsbDialog extends CreateNewGroupDialog {
    public static final C1834980xk5 Companion = new Object() { // from class: X.0xk5
    };
    public C1835000xk7<?, ?> createParams;
    public int statusCodeForCallback;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String errorMsg = "";

    public final C1835000xk7<?, ?> getCreateParams() {
        return this.createParams;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final int getStatusCodeForCallback() {
        return this.statusCodeForCallback;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog
    public String getDefaultName() {
        String str;
        String str2;
        C1835000xk7<?, ?> c1835000xk7 = this.createParams;
        if (c1835000xk7 != null) {
            str = c1835000xk7.LJ;
        } else {
            str = null;
        }
        if (C1748690vUu.LIZ(str)) {
            C1835000xk7<?, ?> c1835000xk72 = this.createParams;
            if (c1835000xk72 == null || (str2 = c1835000xk72.LJ) == null) {
                return "";
            }
            return str2;
        }
        return super.getDefaultName();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog
    public void initAraguments() {
        String str;
        C1835000xk7<?, ?> c1835000xk7 = this.createParams;
        String str2 = null;
        if (c1835000xk7 != null) {
            str = c1835000xk7.LJI;
        } else {
            str = null;
        }
        setMEnterFrom(str);
        C1835000xk7<?, ?> c1835000xk72 = this.createParams;
        if (c1835000xk72 != null) {
            str2 = c1835000xk72.LJII;
        }
        setMAvatarUrl(str2);
    }

    public final void updateRecommendGroupCellState() {
        String str;
        C1835000xk7<?, ?> c1835000xk7 = this.createParams;
        if (c1835000xk7 != null) {
            str = c1835000xk7.LJIIIZ;
        } else {
            str = null;
        }
        C1754270vdu.LJI().LJJIJ(str, true);
    }

    public final String getRealOpenSchema() {
        String str;
        String conversationId;
        C1835000xk7<?, ?> c1835000xk7 = this.createParams;
        if (c1835000xk7 != null && (str = c1835000xk7.LJIILIIL) != null) {
            boolean z = false;
            if (c1835000xk7.LJIIL == 1) {
                z = true;
            }
            if (z) {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    Conversation createNewConversation = getCreateNewConversation();
                    if (createNewConversation != null) {
                        conversationId = createNewConversation.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    return builderBuildUpon.appendQueryParameter("conversation_id", conversationId).build().toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.roo.gr.cre22", "grea1opsc", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.LIZJ(e.toString());
                }
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String conversationId;
        super.onDestroy();
        C1835000xk7<?, ?> c1835000xk7 = this.createParams;
        if (c1835000xk7 != null) {
            Conversation createNewConversation = getCreateNewConversation();
            int i = this.statusCodeForCallback;
            String str = this.errorMsg;
            if (i == 0) {
                InterfaceC1834970xk4 interfaceC1834970xk4 = (InterfaceC1834970xk4) XBridgeKTXKt.createXModel(InterfaceC1834970xk4.class);
                if (createNewConversation == null || (conversationId = createNewConversation.getConversationId()) == null) {
                    conversationId = "";
                }
                interfaceC1834970xk4.setConversationId(conversationId);
                CompletionBlock<OUTPUT> completionBlock = c1835000xk7.LIZIZ;
                if ((completionBlock instanceof CompletionBlock) && completionBlock != 0) {
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1834970xk4, null, 2, null);
                    return;
                }
                return;
            }
            CompletionBlock<OUTPUT> completionBlock2 = c1835000xk7.LIZIZ;
            if (str == null) {
                str = "建群失败";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, i, str, null, 4, null);
        }
    }

    public final void setCreateParams(C1835000xk7<?, ?> c1835000xk7) {
        this.createParams = c1835000xk7;
    }

    public final void setStatusCodeForCallback(int i) {
        this.statusCodeForCallback = i;
    }

    public final void setErrorMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMsg = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog
    public void fillGroupParams(CreateGroupParams params) {
        String string;
        String str;
        int iIntValue;
        Integer num;
        JSONObject jSONObject;
        Iterator<String> itKeys;
        JSONObject jSONObject2;
        String strOptString;
        Intrinsics.checkNotNullParameter(params, "params");
        String uid = C0FQE.LIZIZ().getUid();
        Long longOrNull = null;
        if (uid != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
        }
        params.addUserIdList(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(C0G0D.LJII(longOrNull))));
        try {
            C1835000xk7<?, ?> c1835000xk7 = this.createParams;
            if (c1835000xk7 != null && (jSONObject = c1835000xk7.LJIIJJI) != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    C1835000xk7<?, ?> c1835000xk72 = this.createParams;
                    if (c1835000xk72 != null && (jSONObject2 = c1835000xk72.LJIIJJI) != null && (strOptString = jSONObject2.optString(next)) != null) {
                        params.getExtParams().put(next, strOptString);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.roo.gr.cre22", "fil1grp", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("error");
        }
        Map<String, String> extParams = params.getExtParams();
        Editable text = ((AppCompatEditText) _$_findCachedViewById(R.id.lwi)).getText();
        String str2 = "";
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        extParams.put("group_name", string);
        Map<String, String> extParams2 = params.getExtParams();
        String mAvatarUrl = getMAvatarUrl();
        if (mAvatarUrl != null) {
            str2 = mAvatarUrl;
        }
        extParams2.put("group_icon", str2);
        Map<String, String> extParams3 = params.getExtParams();
        C1835000xk7<?, ?> c1835000xk73 = this.createParams;
        if (c1835000xk73 == null || (str = c1835000xk73.LIZLLL) == null) {
            str = "10";
        }
        extParams3.put("create_source", str);
        C1835000xk7<?, ?> c1835000xk74 = this.createParams;
        if (c1835000xk74 != null && (num = c1835000xk74.LIZJ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        params.setGroupCreateType(iIntValue);
        params.setCallbackForInner(new ALambdaS973S0100000_36(this, 21));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((ImImageView) _$_findCachedViewById(R.id.checkbox)).setVisibility(8);
        _$_findCachedViewById(R.id.hint).setVisibility(8);
        _$_findCachedViewById(R.id.vy1).setVisibility(0);
    }
}
