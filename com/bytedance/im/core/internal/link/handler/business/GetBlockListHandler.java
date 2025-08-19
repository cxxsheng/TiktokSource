package com.bytedance.im.core.internal.link.handler.business;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.BlockListInfo;
import com.bytedance.im.core.model.BlockUserModel;
import com.bytedance.im.core.proto.BlockUserInfo;
import com.bytedance.im.core.proto.GetBlockListResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import java.util.ArrayList;

/* loaded from: classes37.dex */
public class GetBlockListHandler extends IMBaseHandler<BlockListInfo> {
    public GetBlockListHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_BLOCKLIST.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_blocklist_body != null) {
            return true;
        }
        return false;
    }

    public GetBlockListHandler(IMSdkContext iMSdkContext, IRequestListener<BlockListInfo> iRequestListener) {
        super(IMCMD.GET_BLOCKLIST.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        BlockListInfo blockListInfo;
        if (z3(requestItem) && requestItem.p3()) {
            ConvertUtils convertUtils = getConvertUtils();
            GetBlockListResponseBody getBlockListResponseBody = requestItem.e.body.get_blocklist_body;
            convertUtils.getClass();
            if (getBlockListResponseBody == null) {
                blockListInfo = null;
            } else {
                blockListInfo = new BlockListInfo();
                getBlockListResponseBody.has_more.booleanValue();
                getBlockListResponseBody.next_cursor.longValue();
                blockListInfo.LIZ = new ArrayList();
                for (BlockUserInfo blockUserInfo : getBlockListResponseBody.user_info) {
                    BlockUserModel blockUserModel = new BlockUserModel();
                    blockUserInfo.user_id.longValue();
                    blockUserInfo.create_time.longValue();
                    ((ArrayList) blockListInfo.LIZ).add(blockUserModel);
                }
            }
            n3(blockListInfo);
            return;
        }
        k3(requestItem);
    }
}
