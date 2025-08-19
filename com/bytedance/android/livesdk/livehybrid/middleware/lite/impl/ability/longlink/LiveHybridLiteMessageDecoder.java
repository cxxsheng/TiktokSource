package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.longlink;

import X.AbstractC1602990rhu;
import X.C07WH;
import X.C12XH;
import X.C1DGR;
import X.C21248617yr;
import X.C524120KaF;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.message.EntertainmentPaidDataMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import java.lang.reflect.Constructor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveHybridLiteMessageDecoder implements C1DGR {
    public static final ConcurrentHashMap<Class<?>, IProtoDecoder<?>> a = new ConcurrentHashMap<>();
    public static final Map<Integer, Class<EntertainmentPaidDataMessage>> b = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(MessageType.ENTERTAINMENT_PAID_DATA_MESSAGE.getIntType()), EntertainmentPaidDataMessage.class));

    /* loaded from: classes25.dex */
    public static final class FlexDecoderImpl<T> implements IProtoDecoder<T> {
        public final Class<T> type;

        public FlexDecoderImpl(Class<T> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return (T) C21248617yr.LIZIZ(reader, this.type);
        }
    }

    /* loaded from: classes25.dex */
    public static final class ModelXDecoderImpl<T> implements IProtoDecoder<T> {
        public final Constructor<T> constructor;

        public ModelXDecoderImpl(Constructor<T> constructor) {
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            this.constructor = constructor;
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return this.constructor.newInstance(reader);
        }
    }

    @Override // X.C1DGR
    public final IMessage decode(SdkMessage sdkMessage) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
        Integer messageIntType = MessageType.getMessageIntType(sdkMessage.method);
        Class<EntertainmentPaidDataMessage> cls = b.get(messageIntType);
        if (cls == null) {
            C524120KaF c524120KaF = C524120KaF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decode() >>> CAN NOT find messageClass unknown messageType ");
            sb.append(messageIntType);
            C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb));
            return null;
        }
        IProtoDecoder<?> modelXDecoderImpl = a.get(cls);
        if (modelXDecoderImpl == null) {
            if (C07WH.class.isAssignableFrom(cls)) {
                try {
                    Constructor<EntertainmentPaidDataMessage> constructor = cls.getConstructor(ProtoReader.class);
                    Intrinsics.checkNotNull(constructor);
                    modelXDecoderImpl = new ModelXDecoderImpl<>(constructor);
                    a.put(cls, modelXDecoderImpl);
                } catch (NoSuchMethodException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.livehybrid.mid9.lit.im.abi.lon3.LiveHybridLiteMessageDecoder", "trlomodxpro15con32", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    ALogger.e("live_hybrid", "LiveHybridLiteMessageDecoder", e);
                }
            } else {
                if (!FlexModel.class.isAssignableFrom(cls)) {
                    C524120KaF c524120KaF2 = C524120KaF.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("decode() >>> CAN NOT find protoDecoder unknown messageType ");
                    sb2.append(messageIntType);
                    C524120KaF.LIZ(c524120KaF2, StringBuilderCache.release(sb2));
                    return null;
                }
                modelXDecoderImpl = new FlexDecoderImpl<>(cls);
                a.put(cls, modelXDecoderImpl);
            }
        }
        byte[] byteArray = sdkMessage.payload.toByteArray();
        ProtoReader protoReader = new ProtoReader();
        protoReader.setup(new C12XH(byteArray), byteArray.length);
        AbstractC1602990rhu abstractC1602990rhu = (AbstractC1602990rhu) modelXDecoderImpl.decode(protoReader);
        if (abstractC1602990rhu instanceof AbstractC1602990rhu) {
            Integer msg_type = sdkMessage.msg_type;
            Intrinsics.checkNotNullExpressionValue(msg_type, "msg_type");
            abstractC1602990rhu.setGeneralMessageType(msg_type.intValue());
            abstractC1602990rhu.timestamp = sdkMessage.timestamp;
            abstractC1602990rhu.setMessageFrom(!sdkMessage.fromHttp ? 1 : 0);
            abstractC1602990rhu.rawPayload = byteArray;
            abstractC1602990rhu.messageExtra = sdkMessage.message_extra;
            abstractC1602990rhu.setCurrUserIsAnchor(false);
            abstractC1602990rhu.checkValid();
        } else {
            if (abstractC1602990rhu != null) {
            }
            return null;
        }
        if (abstractC1602990rhu.baseMessage == null) {
            return null;
        }
        return abstractC1602990rhu;
    }
}
