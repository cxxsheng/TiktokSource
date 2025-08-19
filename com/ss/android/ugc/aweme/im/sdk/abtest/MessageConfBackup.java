package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenuConf;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes31.dex */
public final class MessageConfBackup {

    @SerializedName("message_type_setting_list")
    public List<MessageMenuConf> msgSettingList;

    public final List<MessageMenuConf> getMsgSettingList() {
        return this.msgSettingList;
    }

    public MessageConfBackup() {
        MessageMenuConf messageMenuConf = new MessageMenuConf();
        messageMenuConf.LJI(88);
        messageMenuConf.LJ(8800);
        messageMenuConf.LJII("170600");
        messageMenuConf.LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 0}));
        MessageMenuConf messageMenuConf2 = new MessageMenuConf();
        messageMenuConf2.LJI(88);
        messageMenuConf2.LJ(8801);
        messageMenuConf2.LJII("180100");
        messageMenuConf2.LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 0}));
        MessageMenuConf messageMenuConf3 = new MessageMenuConf();
        messageMenuConf3.LJI(88);
        messageMenuConf3.LJ(8802);
        messageMenuConf3.LJII("190300");
        messageMenuConf3.LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 3, 0}));
        MessageMenuConf messageMenuConf4 = new MessageMenuConf();
        messageMenuConf4.LJI(88);
        messageMenuConf4.LJ(8803);
        messageMenuConf4.LJII("200500");
        messageMenuConf4.LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 0}));
        MessageMenuConf messageMenuConf5 = new MessageMenuConf();
        messageMenuConf5.LJI(88);
        messageMenuConf5.LJ(8805);
        messageMenuConf5.LJII("200500");
        messageMenuConf5.LJFF(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 0}));
        this.msgSettingList = CollectionsKt__CollectionsKt.listOf((Object[]) new MessageMenuConf[]{messageMenuConf, messageMenuConf2, messageMenuConf3, messageMenuConf4, messageMenuConf5});
    }

    public final void setMsgSettingList(List<MessageMenuConf> list) {
        this.msgSettingList = list;
    }
}
