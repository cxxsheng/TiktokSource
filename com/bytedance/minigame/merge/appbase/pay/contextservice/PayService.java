package com.bytedance.minigame.merge.appbase.pay.contextservice;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.serviceapi.hostimpl.pay.model.WxMpPayParamEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class PayService extends ContextService<BdpAppContext> {

    /* loaded from: classes41.dex */
    public interface H5PayListener {
        void onClientNotInstalled();

        void onPayFail(String str);

        void onPayOk();

        void onTriggerClientPay();
    }

    /* loaded from: classes43.dex */
    public interface IPayNotificationHolder {
        void cancel();
    }

    public abstract void aliPay(String str, SimpleOperateListener simpleOperateListener);

    public abstract IPayNotificationHolder createPayNotification();

    public abstract void payOnH5(String str, String str2, H5PayViewLocation h5PayViewLocation, H5PayListener h5PayListener);

    public abstract void reportPayInformation();

    public abstract void wxPay(WxMpPayParamEntity wxMpPayParamEntity, SimpleOperateListener simpleOperateListener);

    public static final class H5PayViewLocation {
        public final int height;
        public final int width;
        public final int x;
        public final int y;

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public H5PayViewLocation(int i, int i2, int i3, int i4) {
            this.x = i;
            this.y = i2;
            this.width = i3;
            this.height = i4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
