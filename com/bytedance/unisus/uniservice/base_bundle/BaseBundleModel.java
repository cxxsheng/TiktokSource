package com.bytedance.unisus.uniservice.base_bundle;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.basebundle.BaseBundleInfo;
import com.bytedance.unisus.proto.basebundle.BaseBundleList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes4.dex */
public final class BaseBundleModel {
    public final Map<String, UnisusBaseBundleModel> bizMap;
    public final UnisusBaseBundleModel mainBundle;
    public final ByteBuffer serialized;

    public final UnisusBaseBundleModel getBaseBundleModel() {
        return this.mainBundle;
    }

    public final IBaseBundleVersionInfo getVersionInfo() {
        return getBaseBundleModel().getVersionInfo();
    }

    public final UnisusBaseBundleBizPair[] getBizVersionList() {
        List<Pair> list = MapsKt___MapsKt.toList(this.bizMap);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Pair pair : list) {
            String str = (String) pair.getFirst();
            String updateVersionStr = ((UnisusBaseBundleModel) pair.getSecond()).getVersionInfo().getUpdateVersionStr();
            Intrinsics.checkExpressionValueIsNotNull(updateVersionStr, "it.second.versionInfo.updateVersionStr");
            arrayList.add(new UnisusBaseBundleBizPair(str, updateVersionStr));
        }
        Object[] array = arrayList.toArray(new UnisusBaseBundleBizPair[0]);
        if (array != null) {
            return (UnisusBaseBundleBizPair[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final UnisusBaseBundleModel getBizBundleModel(String str) {
        return this.bizMap.get(str);
    }

    public BaseBundleModel(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity());
        byteBufferAllocateDirect.put(byteBuffer);
        this.serialized = byteBufferAllocateDirect;
        byteBuffer.rewind();
        BaseBundleList baseBundleList = new BaseBundleList(new BaseBundleInfo(), new BaseBundleInfo[0]);
        Deserializer deserializer = new Deserializer(byteBuffer);
        ByteBuffer buffer = deserializer.getBuffer();
        int iLimit = buffer.limit();
        int iPosition = buffer.position();
        while (iPosition < iLimit) {
            int id = deserializer.readId();
            int iPosition2 = buffer.position();
            int i = id & 7;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 5) {
                            iPosition = iPosition2 + 4;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("unreachable");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }
                    } else {
                        int varLen = deserializer.readVarLen();
                        iPosition = buffer.position() + varLen;
                        byteBufferSlice = buffer.slice();
                        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice.limit(varLen);
                        baseBundleList._parse(id, byteBufferSlice);
                        buffer.position(iPosition);
                    }
                } else {
                    iPosition = iPosition2 + 8;
                }
            } else {
                iPosition = iPosition2 + 1;
            }
            byteBufferSlice = buffer;
            baseBundleList._parse(id, byteBufferSlice);
            buffer.position(iPosition);
        }
        this.mainBundle = new UnisusBaseBundleModel(baseBundleList.base);
        BaseBundleInfo[] baseBundleInfoArr = baseBundleList.bizModels;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(baseBundleInfoArr.length), 16));
        for (BaseBundleInfo baseBundleInfo : baseBundleInfoArr) {
            Pair pair = TuplesKt.to(baseBundleInfo.bizName, new UnisusBaseBundleModel(baseBundleInfo));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.bizMap = linkedHashMap;
    }
}
