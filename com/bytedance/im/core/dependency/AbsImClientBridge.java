package com.bytedance.im.core.dependency;

import X.InterfaceC20431714qO;
import com.bytedance.im.core.client.TrustedCertAuth;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.tencent.wcdb.base.WCDBException;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public abstract class AbsImClientBridge implements IClientBridge {
    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean canShowEmptyConversation(Conversation conversation) {
        return IClientBridge.CC.$default$canShowEmptyConversation(this, conversation);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public boolean canUpdateMsgTableFlag() {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public void doDBProxy() {
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean dropWSRequest(String str) {
        return IClientBridge.CC.$default$dropWSRequest(this, str);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean enableNewUserSplitDbAB() {
        return IClientBridge.CC.$default$enableNewUserSplitDbAB(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean enableStranger() {
        return IClientBridge.CC.$default$enableStranger(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public /* synthetic */ String getAccess() {
        return IClientBridge.CC.$default$getAccess(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ byte[] getAiChatContext(Conversation conversation, Message message) {
        return IClientBridge.CC.$default$getAiChatContext(this, conversation, message);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ String getBizInfo() {
        return IClientBridge.CC.$default$getBizInfo(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public /* synthetic */ String getBizName() {
        return IClientBridge.CC.$default$getBizName(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public IExtendMsgHandler getExtendMsgHandler() {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ String getPrefix() {
        return IClientBridge.CC.$default$getPrefix(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public Map<String, String> getRequestCommonHeader() {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public InterfaceC20431714qO getSearchBridge() {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ TrustedCertAuth getTrustedCertAuth() {
        return IClientBridge.CC.$default$getTrustedCertAuth(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void interceptBuildLocalConversation(Conversation conversation) {
        IClientBridge.CC.$default$interceptBuildLocalConversation(this, conversation);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public boolean interceptNoWsPullLink() {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean isAppBackground() {
        return IClientBridge.CC.$default$isAppBackground(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public boolean isNewUser() {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public ISP kevaSP(String str) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void logD(String str) {
        IClientBridge.CC.$default$logD(this, str);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public void logRequest(int i) {
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean matchNewUserSingleAB() {
        return IClientBridge.CC.$default$matchNewUserSingleAB(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean matchNewUserSplitAB() {
        return IClientBridge.CC.$default$matchNewUserSplitAB(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean needUpdateConvTime(Message message) {
        return IClientBridge.CC.$default$needUpdateConvTime(this, message);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void onAuthError(int i) {
        IClientBridge.CC.$default$onAuthError(this, i);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean onDiskFullDbCorruption(boolean z, String str, WCDBException wCDBException, Function1 function1) {
        return IClientBridge.CC.$default$onDiskFullDbCorruption(this, true, str, wCDBException, null);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void onGlobalMsgPulled(boolean z, boolean z2) {
        IClientBridge.CC.$default$onGlobalMsgPulled(this, z, z2);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public void onGlobalPulling(int i, int i2) {
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void onInitMsgMetrics(String str, JSONObject jSONObject) {
        IClientBridge.CC.$default$onInitMsgMetrics(this, str, jSONObject);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public void onPullRecentMsg(int i, String str, int i2) {
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void onRecentLinkEnd(int i, String str, int i2, int i3, boolean z) {
        IClientBridge.CC.$default$onRecentLinkEnd(this, i, str, i2, i3, z);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void onRecentLinkStart(int i, String str) {
        IClientBridge.CC.$default$onRecentLinkStart(this, i, str);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void reportException(Throwable th, String str) {
        IClientBridge.CC.$default$reportException(this, th, str);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void transformSafeReaders(Map map, Function2 function2) {
        IClientBridge.CC.$default$transformSafeReaders(this, map, function2);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean updateMsgWhenWriteFail(int i) {
        return IClientBridge.CC.$default$updateMsgWhenWriteFail(this, i);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ boolean waitForNoWait() {
        return IClientBridge.CC.$default$waitForNoWait(this);
    }
}
