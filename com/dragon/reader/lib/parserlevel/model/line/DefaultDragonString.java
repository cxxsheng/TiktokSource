package com.dragon.reader.lib.parserlevel.model.line;

import com.dragon.reader.lib.model.range.DragonIntRange;
import com.dragon.reader.lib.model.range.DragonRange;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes43.dex */
public final class DefaultDragonString extends DragonString {
    public final LinkedList<Float> charWidthList;
    public final StringBuilder f;

    @Override // com.dragon.reader.lib.parserlevel.model.line.DragonString
    public final List getCharWidthList() {
        return this.charWidthList;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.DragonString
    public final CharSequence getText() {
        return this.f;
    }

    public DefaultDragonString(int i) {
        super(i);
        this.f = new StringBuilder(22);
        this.charWidthList = new LinkedList<>();
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.MutableString
    public final void append(DragonString dragonString) {
        this.f.append(dragonString.getText());
        this.charWidthList.addAll(dragonString.getCharWidthList());
        Iterator<T> it = dragonString.getCharWidthList().iterator();
        while (it.hasNext()) {
            LIZLLL(getTextWidth() + ((Number) it.next()).floatValue());
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.MutableString
    public final float delete(int i) {
        float fFloatValue = 0.0f;
        if (i <= this.f.length()) {
            StringBuilder sb = this.f;
            sb.delete(sb.length() - i, this.f.length());
            for (int i2 = 0; i2 < i; i2++) {
                Float f = (Float) CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.charWidthList);
                if (f != null) {
                    fFloatValue += f.floatValue();
                }
            }
            LIZLLL(getTextWidth() - fFloatValue);
            final int length = length();
            final ArrayList arrayList = new ArrayList();
            Set<Map.Entry<DragonIntRange, HashMap<String, Object>>> setEntrySet = this.b.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "attrsRangeMap.entries");
            CollectionsKt__MutableCollectionsKt.removeAll(setEntrySet, new Function1<Map.Entry<DragonIntRange, HashMap<String, Object>>, Boolean>() { // from class: com.dragon.reader.lib.parserlevel.model.line.DragonString$fixInvalidAttrRange$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Map.Entry<DragonIntRange, HashMap<String, Object>> entry) {
                    boolean z;
                    Map.Entry<DragonIntRange, HashMap<String, Object>> entry2 = entry;
                    DragonIntRange key = entry2.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                    if (Intrinsics.compare(key.getUpper().intValue(), length) > 0) {
                        arrayList.add(entry2);
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            });
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                HashMap map = this.b;
                Integer num = (Integer) ((DragonRange) entry.getKey()).getLower();
                Intrinsics.checkExpressionValueIsNotNull(num, "it.key.lower");
                map.put(new DragonIntRange(num.intValue(), length), entry.getValue());
            }
        }
        return fFloatValue;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.MutableString
    public final void append(char c, float f) {
        this.f.append(c);
        this.charWidthList.add(Float.valueOf(f));
        LIZLLL(getTextWidth() + f);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.MutableString
    public final void setText(String str, float f) {
        StringsKt.clear(this.f);
        this.charWidthList.clear();
        this.f.append(str);
        this.charWidthList.add(Float.valueOf(f));
        LIZLLL(f);
    }
}
