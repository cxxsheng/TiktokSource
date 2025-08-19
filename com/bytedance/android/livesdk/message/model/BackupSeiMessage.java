package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2590109yi;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.BackupSEIMessage")
/* loaded from: classes51.dex */
public final class BackupSeiMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C2590109yi Companion = new C2590109yi();
    public static final InterfaceC21248117ym<BackupSeiMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_sei_data;
    public static final InterfaceC21252217zR meta_source;
    public static final InterfaceC21252217zR meta_stream_id;

    @SerializedName("sei_data")
    public String _backupSeiListStr;

    @SerializedName("source")
    public String _source;

    @SerializedName("stream_id")
    public String _streamId;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getBackupSeiListStr() {
        return this._backupSeiListStr;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getSource() {
        return this._source;
    }

    public final String getStreamId() {
        return this._streamId;
    }

    public final String get_backupSeiListStr() {
        return this._backupSeiListStr;
    }

    public final String get_source() {
        return this._source;
    }

    public final String get_streamId() {
        return this._streamId;
    }

    public final void set_backupSeiListStr(String str) {
        this._backupSeiListStr = str;
    }

    public final void set_source(String str) {
        this._source = str;
    }

    public final void set_streamId(String str) {
        this._streamId = str;
    }

    public BackupSeiMessage() {
        this.type = MessageType.BACKUP_SEI_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("sei_data", 4, c260390A2g, null);
        meta_sei_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("source", 3, c260390A2g, null);
        meta_source = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("stream_id", 5, c260390A2g, null);
        meta_stream_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1325));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BackupSeiMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BackupSEIMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(BackupSeiMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BackupSeiMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.BACKUP_SEI_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
