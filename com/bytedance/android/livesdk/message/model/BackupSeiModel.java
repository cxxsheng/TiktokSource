package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C0AIS;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.BackupSEI")
/* loaded from: classes51.dex */
public final class BackupSeiModel implements InterfaceC2508409lX {
    public static final C0AIS Companion = new C0AIS();
    public static final InterfaceC21248117ym<BackupSeiModel> META;
    public static final InterfaceC21252217zR meta_key_frame_only;
    public static final InterfaceC21252217zR meta_pts;
    public static final InterfaceC21252217zR meta_sei;
    public static final InterfaceC21252217zR meta_sei_index;
    public static final InterfaceC21252217zR meta_sei_key_list;

    @SerializedName("sei")
    public String _backupSei;

    @SerializedName("key_frame_only")
    public boolean _keyFrameOnly;

    @SerializedName("pts")
    public long _pts;

    @SerializedName("sei_index")
    public long _seiIndex;

    @SerializedName("sei_key_list")
    public List<String> _seiKeyList;
    public String backupFromSource;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getBackupSei() {
        return this._backupSei;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final boolean getKeyFrameOnly() {
        return this._keyFrameOnly;
    }

    public final long getPts() {
        return this._pts;
    }

    public final long getSeiIndex() {
        return this._seiIndex;
    }

    public final List<String> getSeiKeyList() {
        return this._seiKeyList;
    }

    public final String get_backupSei() {
        return this._backupSei;
    }

    public final boolean get_keyFrameOnly() {
        return this._keyFrameOnly;
    }

    public final long get_pts() {
        return this._pts;
    }

    public final long get_seiIndex() {
        return this._seiIndex;
    }

    public final List<String> get_seiKeyList() {
        return this._seiKeyList;
    }

    public final void setBackupSei(String str) {
        this._backupSei = str;
    }

    public final void setKeyFrameOnly(boolean z) {
        this._keyFrameOnly = z;
    }

    public final void setPts(long j) {
        this._pts = j;
    }

    public final void setSeiIndex(long j) {
        this._seiIndex = j;
    }

    public final void setSeiKeyList(List<String> list) {
        this._seiKeyList = list;
    }

    public final void set_backupSei(String str) {
        this._backupSei = str;
    }

    public final void set_keyFrameOnly(boolean z) {
        this._keyFrameOnly = z;
    }

    public final void set_pts(long j) {
        this._pts = j;
    }

    public final void set_seiIndex(long j) {
        this._seiIndex = j;
    }

    public final void set_seiKeyList(List<String> list) {
        this._seiKeyList = list;
    }

    public final String getBackupFromSource() {
        return this.backupFromSource;
    }

    public BackupSeiModel() {
        this.backupFromSource = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final BackupSeiModel deepCopy() {
        BackupSeiModel backupSeiModel = new BackupSeiModel();
        backupSeiModel.setSeiKeyList(getSeiKeyList());
        backupSeiModel.setBackupSei(getBackupSei());
        backupSeiModel.setSeiIndex(getSeiIndex());
        backupSeiModel.setKeyFrameOnly(getKeyFrameOnly());
        backupSeiModel.backupFromSource = this.backupFromSource;
        return backupSeiModel;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"pts\": ");
        sb.append(getPts());
        sb.append(", \"sei_key_list\": ");
        sb.append(getSeiKeyList());
        sb.append(", \"backupFromSource\": ");
        sb.append(this.backupFromSource);
        sb.append(", \"sei\": ");
        sb.append(getBackupSei());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("pts", 1, c0a2z, null);
        meta_pts = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("sei_key_list", 2, new C1607280rop(c260390A2g), null);
        meta_sei_key_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sei", 3, c260390A2g, null);
        meta_sei = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sei_index", 4, c0a2z, null);
        meta_sei_index = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("key_frame_only", 5, C260360A2d.LIZJ, null);
        meta_key_frame_only = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BackupSeiModel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BackupSEI");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(BackupSeiModel.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setBackupFromSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backupFromSource = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BackupSeiModel(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.backupFromSource = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._seiKeyList == null) {
            this._seiKeyList = new ArrayList();
        }
    }
}
