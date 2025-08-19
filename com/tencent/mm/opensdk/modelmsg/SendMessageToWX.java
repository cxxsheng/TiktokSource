package com.tencent.mm.opensdk.modelmsg;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.utils.Log;

/* loaded from: classes49.dex */
public class SendMessageToWX {

    public interface IWXSceneDataObject {
        boolean checkArgs();

        int getJumpType();

        void serialize(Bundle bundle);

        void unserialize(Bundle bundle);
    }

    public static class Req extends BaseReq {
        public WXMediaMessage message;
        public int scene;
        public IWXSceneDataObject sceneDataObject;
        public String userOpenId;

        public Req() {
        }

        public Req(Bundle bundle) {
            fromBundle(bundle);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
        @Override // com.tencent.mm.opensdk.modelbase.BaseReq
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean checkArgs() {
            /*
                r4 = this;
                com.tencent.mm.opensdk.modelmsg.WXMediaMessage r0 = r4.message
                java.lang.String r2 = "MicroMsg.SDK.SendMessageToWX.Req"
                r3 = 0
                if (r0 != 0) goto Ld
                java.lang.String r0 = "checkArgs fail ,message is null"
            L9:
                com.tencent.mm.opensdk.utils.Log.e(r2, r0)
                return r3
            Ld:
                com.tencent.mm.opensdk.modelmsg.WXMediaMessage$IMediaObject r0 = r0.mediaObject
                int r1 = r0.type()
                r0 = 6
                if (r1 != r0) goto L26
                int r1 = r4.scene
                r0 = 2
                if (r1 != r0) goto L26
                com.tencent.mm.opensdk.modelmsg.WXMediaMessage r0 = r4.message
                com.tencent.mm.opensdk.modelmsg.WXMediaMessage$IMediaObject r1 = r0.mediaObject
                com.tencent.mm.opensdk.modelmsg.WXFileObject r1 = (com.tencent.mm.opensdk.modelmsg.WXFileObject) r1
                r0 = 26214400(0x1900000, float:5.2897246E-38)
                r1.setContentLengthLimit(r0)
            L26:
                int r1 = r4.scene
                r0 = 3
                if (r1 != r0) goto L32
                java.lang.String r0 = r4.userOpenId
                if (r0 != 0) goto L3e
                java.lang.String r0 = "Send specifiedContact userOpenId can not be null."
                goto L9
            L32:
                if (r1 == r0) goto L3e
                r0 = 4
                if (r1 != r0) goto L67
                com.tencent.mm.opensdk.modelmsg.SendMessageToWX$IWXSceneDataObject r0 = r4.sceneDataObject
                if (r0 != 0) goto L45
                java.lang.String r0 = "checkArgs fail, sceneDataObject is null"
                goto L9
            L3e:
                java.lang.String r0 = r4.openId
                if (r0 != 0) goto L67
                java.lang.String r0 = "Send specifiedContact openid can not be null."
                goto L9
            L45:
                com.tencent.mm.opensdk.modelmsg.WXMediaMessage r0 = r4.message
                int r1 = r0.getType()
                r0 = 1
                if (r1 != r0) goto L55
                com.tencent.mm.opensdk.modelmsg.SendMessageToWX$IWXSceneDataObject r0 = r4.sceneDataObject
                boolean r0 = r0.checkArgs()
                return r0
            L55:
                com.tencent.mm.opensdk.modelmsg.WXMediaMessage r0 = r4.message
                boolean r0 = r0.checkArgs()
                if (r0 == 0) goto L66
                com.tencent.mm.opensdk.modelmsg.SendMessageToWX$IWXSceneDataObject r0 = r4.sceneDataObject
                boolean r0 = r0.checkArgs()
                if (r0 == 0) goto L66
                r3 = 1
            L66:
                return r3
            L67:
                com.tencent.mm.opensdk.modelmsg.WXMediaMessage r0 = r4.message
                boolean r0 = r0.checkArgs()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.opensdk.modelmsg.SendMessageToWX.Req.checkArgs():boolean");
        }

        @Override // com.tencent.mm.opensdk.modelbase.BaseReq
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.message = WXMediaMessage.Builder.fromBundle(bundle);
            this.scene = bundle.getInt("_wxapi_sendmessagetowx_req_scene");
            this.userOpenId = bundle.getString("_wxapi_sendmessagetowx_req_use_open_id");
            String string = bundle.getString("_scene_data_object_identifier");
            if (string != null) {
                try {
                    IWXSceneDataObject iWXSceneDataObject = (IWXSceneDataObject) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(string).newInstance();
                    this.sceneDataObject = iWXSceneDataObject;
                    iWXSceneDataObject.unserialize(bundle);
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get WXSceneDataObject from bundle failed: unknown ident ");
                    sb.append(string);
                    sb.append(", ex = ");
                    sb.append(e.getMessage());
                    Log.e("MicroMsg.SDK.SendMessageToWX.Req", StringBuilderCache.release(sb));
                }
            }
        }

        @Override // com.tencent.mm.opensdk.modelbase.BaseReq
        public int getType() {
            return 2;
        }

        @Override // com.tencent.mm.opensdk.modelbase.BaseReq
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putAll(WXMediaMessage.Builder.toBundle(this.message));
            bundle.putInt("_wxapi_sendmessagetowx_req_scene", this.scene);
            bundle.putInt("_wxapi_sendmessagetowx_req_media_type", this.message.getType());
            bundle.putString("_wxapi_sendmessagetowx_req_use_open_id", this.userOpenId);
            IWXSceneDataObject iWXSceneDataObject = this.sceneDataObject;
            if (iWXSceneDataObject != null) {
                bundle.putString("_scene_data_object_identifier", iWXSceneDataObject.getClass().getName());
                this.sceneDataObject.serialize(bundle);
            }
        }
    }

    public static class Resp extends BaseResp {
        public Resp() {
        }

        public Resp(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.tencent.mm.opensdk.modelbase.BaseResp
        public boolean checkArgs() {
            return true;
        }

        @Override // com.tencent.mm.opensdk.modelbase.BaseResp
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
        }

        @Override // com.tencent.mm.opensdk.modelbase.BaseResp
        public int getType() {
            return 2;
        }

        @Override // com.tencent.mm.opensdk.modelbase.BaseResp
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
        }
    }
}
