package com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean;

import X.C928730aAO;
import X.InterfaceC202597148y;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feedliveshare.api.model.Channel;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class Msg implements InterfaceC202597148y, Serializable {
    public transient Channel a;
    public transient Object c;

    @SerializedName("cmd")
    public Integer cmd;
    public transient Pair<String, String> d;

    @SerializedName("ext")
    public CopyOnWriteArrayList<FeedShareAwemeSimpleInfo> ext;

    @SerializedName("fid")
    public String fid;

    @SerializedName("from")
    public String from;

    @SerializedName("ids")
    public CopyOnWriteArrayList<String> ids;

    @SerializedName("progress")
    public List<Integer> progress;

    @SerializedName("to")
    public String to;

    @SerializedName("ts")
    public Long ts;

    @SerializedName("type")
    public Integer type;

    @SerializedName("v")
    public Integer v;

    @SerializedName("speed")
    public Integer speed = 1000;

    @SerializedName("feed_ts")
    public Long feedUpdateTs = -1L;

    @SerializedName("init_ts")
    public Long videoUpdateTs = -1L;

    @SerializedName("op_time")
    public Long operateTs = -1L;

    @SerializedName("is_clear")
    public Boolean isClear = Boolean.FALSE;
    public transient ConcurrentSkipListMap<Integer, FeedShareAwemeSimpleInfo> b = new ConcurrentSkipListMap<>();

    @Deprecated(message = "兼容1680以前版本，后续去掉")
    public static /* synthetic */ void getFrom$annotations() {
    }

    public final ConcurrentSkipListMap<Integer, FeedShareAwemeSimpleInfo> getAweIdSortedMap() {
        return this.b;
    }

    public final Channel getChannel() {
        return this.a;
    }

    public final Integer getCmd() {
        return this.cmd;
    }

    public final Object getData() {
        return this.c;
    }

    public final CopyOnWriteArrayList<FeedShareAwemeSimpleInfo> getExt() {
        return this.ext;
    }

    public final Long getFeedUpdateTs() {
        return this.feedUpdateTs;
    }

    public final String getFid() {
        return this.fid;
    }

    public final String getFrom() {
        return this.from;
    }

    public final CopyOnWriteArrayList<String> getIds() {
        return this.ids;
    }

    public final Long getOperateTs() {
        return this.operateTs;
    }

    public final List<Integer> getProgress() {
        return this.progress;
    }

    public final Integer getSpeed() {
        return this.speed;
    }

    public final String getTo() {
        return this.to;
    }

    public final Long getTs() {
        return this.ts;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Integer getV() {
        return this.v;
    }

    public final Long getVideoUpdateTs() {
        return this.videoUpdateTs;
    }

    public final Boolean isClear() {
        return this.isClear;
    }

    @Override // X.InterfaceC202597148y
    public void recycle() {
        this.cmd = null;
        this.ts = null;
        this.v = null;
        this.to = null;
        this.from = null;
        this.a = null;
        ConcurrentSkipListMap<Integer, FeedShareAwemeSimpleInfo> concurrentSkipListMap = this.b;
        if (concurrentSkipListMap != null) {
            concurrentSkipListMap.clear();
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.ids;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        CopyOnWriteArrayList<FeedShareAwemeSimpleInfo> copyOnWriteArrayList2 = this.ext;
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.clear();
        }
        this.isClear = Boolean.FALSE;
        this.d = null;
        this.type = null;
        this.fid = null;
        this.progress = null;
    }

    public final Pair<String, String> getCurAweIdFromAnchor() {
        String str;
        Pair<String, String> pair = this.d;
        if (pair != null) {
            return pair;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.ids;
        if (copyOnWriteArrayList != null) {
            Iterator<String> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next != null && StringsKt__StringsKt.contains$default((CharSequence) next, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) next, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 2) {
                        str = (String) listSplit$default.get(1);
                    } else {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    this.d = new Pair<>(str, null);
                }
            }
        }
        return this.d;
    }

    public String toString() {
        return "Msg(cmd=" + this.cmd + ", ts=" + this.ts + ", v=" + this.v + ", to=" + this.to + ", from=" + this.from + ", channel=" + this.a + ", isclear = " + this.isClear + " aweIdSortedMap=" + this.b + ", ids=" + this.ids + ", fid" + this.fid + ", feedUpdateTs=" + this.feedUpdateTs + " init_ts=" + this.videoUpdateTs + ", op_clock=" + this.operateTs + ')';
    }

    public final void setChannel(Channel channel) {
        this.a = channel;
    }

    public final void setClear(Boolean bool) {
        this.isClear = bool;
    }

    public final void setCmd(Integer num) {
        this.cmd = num;
    }

    public final void setData(Object obj) {
        this.c = obj;
    }

    public final void setExt(CopyOnWriteArrayList<FeedShareAwemeSimpleInfo> copyOnWriteArrayList) {
        this.ext = copyOnWriteArrayList;
    }

    public final void setFeedUpdateTs(Long l) {
        this.feedUpdateTs = l;
    }

    public final void setFid(String str) {
        this.fid = str;
    }

    public final void setFrom(String str) {
        this.from = str;
    }

    public final void setIds(CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        this.ids = copyOnWriteArrayList;
    }

    public final void setOperateTs(Long l) {
        this.operateTs = l;
    }

    public final void setProgress(List<Integer> list) {
        this.progress = list;
    }

    public final void setSpeed(Integer num) {
        this.speed = num;
    }

    public final void setTo(String str) {
        this.to = str;
    }

    public final void setTs(Long l) {
        this.ts = l;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setV(Integer num) {
        this.v = num;
    }

    public final void setVideoUpdateTs(Long l) {
        this.videoUpdateTs = l;
    }

    public final void setAweIdSortedMap(ConcurrentSkipListMap<Integer, FeedShareAwemeSimpleInfo> concurrentSkipListMap) {
        Intrinsics.checkNotNullParameter(concurrentSkipListMap, "<set-?>");
        this.b = concurrentSkipListMap;
    }

    public final void update(Msg msg) {
        Integer num;
        Long l;
        Integer num2;
        String str;
        String str2;
        Integer num3;
        Channel channel;
        String str3;
        Long l2;
        Long l3;
        Long l4;
        Boolean bool;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        CopyOnWriteArrayList<String> copyOnWriteArrayList2;
        List<Integer> list = null;
        if (msg != null) {
            num = msg.cmd;
        } else {
            num = null;
        }
        this.cmd = num;
        if (msg != null) {
            l = msg.ts;
        } else {
            l = null;
        }
        this.ts = l;
        if (msg != null) {
            num2 = msg.v;
        } else {
            num2 = null;
        }
        this.v = num2;
        if (msg != null) {
            str = msg.to;
        } else {
            str = null;
        }
        this.to = str;
        if (msg != null) {
            str2 = msg.from;
        } else {
            str2 = null;
        }
        this.from = str2;
        if (msg != null) {
            num3 = msg.type;
        } else {
            num3 = null;
        }
        this.type = num3;
        if (msg != null) {
            channel = msg.a;
        } else {
            channel = null;
        }
        this.a = channel;
        if (msg != null) {
            str3 = msg.fid;
        } else {
            str3 = null;
        }
        this.fid = str3;
        if (msg != null) {
            l2 = msg.feedUpdateTs;
        } else {
            l2 = null;
        }
        this.feedUpdateTs = l2;
        if (msg != null) {
            l3 = msg.videoUpdateTs;
        } else {
            l3 = null;
        }
        this.videoUpdateTs = l3;
        if (msg != null) {
            l4 = msg.operateTs;
        } else {
            l4 = null;
        }
        this.operateTs = l4;
        if (msg != null) {
            bool = msg.isClear;
        } else {
            bool = null;
        }
        this.isClear = bool;
        if (msg != null) {
            list = msg.progress;
        }
        this.progress = list;
        if (this.ids == null) {
            this.ids = new CopyOnWriteArrayList<>();
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList3 = this.ids;
        if (copyOnWriteArrayList3 != null) {
            copyOnWriteArrayList3.clear();
        }
        if (msg != null && (copyOnWriteArrayList = msg.ids) != null && (copyOnWriteArrayList2 = this.ids) != null) {
            copyOnWriteArrayList2.addAll(copyOnWriteArrayList);
        }
    }

    public final void appendAweId(Integer num, String str) {
        if (str == null) {
            return;
        }
        appendAweId(null, num, str);
    }

    public final void appendAweId(Integer num, Integer num2, String... aweIds) {
        String string;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(aweIds, "aweIds");
        StringBuilder sb = new StringBuilder();
        int length = aweIds.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str = aweIds[i];
            int i3 = i2 + 1;
            if (!TextUtils.isEmpty(str)) {
                if (i2 > 0) {
                    sb.append(Constants.COLON_SEPARATOR);
                }
                if (str == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "story_", "", false, 4, (Object) null)) == null) {
                    strReplace$default = "";
                }
                sb.append(strReplace$default);
            }
            i++;
            i2 = i3;
        }
        if (num != null && num.intValue() >= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(num);
            sb2.append(':');
            sb2.append((Object) sb);
            string = StringBuilderCache.release(sb2);
        } else {
            string = sb.toString();
            Intrinsics.checkNotNull(string);
        }
        if (this.ids == null) {
            this.ids = new CopyOnWriteArrayList<>();
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.ids;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(string);
        }
        if (num2 != null) {
            int iIntValue = num2.intValue();
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Long lLIZ = C928730aAO.LIZ(string2);
            if (lLIZ != null) {
                if (this.ext == null) {
                    this.ext = new CopyOnWriteArrayList<>();
                }
                CopyOnWriteArrayList<FeedShareAwemeSimpleInfo> copyOnWriteArrayList2 = this.ext;
                if (copyOnWriteArrayList2 != null) {
                    copyOnWriteArrayList2.add(new FeedShareAwemeSimpleInfo(lLIZ, iIntValue));
                }
            }
        }
    }
}
