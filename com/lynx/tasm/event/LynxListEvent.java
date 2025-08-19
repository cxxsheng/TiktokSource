package com.lynx.tasm.event;

import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.utils.PixelUtils;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public class LynxListEvent extends LynxDetailEvent {
    public void setCellParams(int i) {
        addDetail("position", Integer.valueOf(i));
    }

    private void addAttachCells(JavaOnlyArray javaOnlyArray) {
        if (javaOnlyArray == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < javaOnlyArray.size(); i++) {
            JavaOnlyMap map = javaOnlyArray.getMap(i);
            if (map != null && !map.isEmpty()) {
                arrayList.add(map);
            }
        }
        addDetail("attachedCells", arrayList);
    }

    public LynxListEvent(int i, String str) {
        super(i, str);
    }

    public static LynxListEvent createListEvent(int i, String str) {
        return new LynxListEvent(i, str);
    }

    public void setListScrollStateChangeParams(int i, JavaOnlyArray javaOnlyArray) {
        addDetail("state", Integer.valueOf(i));
        if (javaOnlyArray != null) {
            addAttachCells(javaOnlyArray);
        }
    }

    public void setScrollParams(int i, int i2, int i3, int i4, JavaOnlyArray javaOnlyArray) {
        addDetail("scrollLeft", Float.valueOf(PixelUtils.pxToDip(i)));
        addDetail("scrollTop", Float.valueOf(PixelUtils.pxToDip(i2)));
        addDetail("deltaX", Float.valueOf(PixelUtils.pxToDip(i3)));
        addDetail("deltaY", Float.valueOf(PixelUtils.pxToDip(i4)));
        addAttachCells(javaOnlyArray);
    }
}
