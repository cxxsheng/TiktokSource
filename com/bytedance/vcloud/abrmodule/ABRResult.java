package com.bytedance.vcloud.abrmodule;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class ABRResult {
    public List<ABRResultElement> elements = new ArrayList();

    public int size() {
        return this.elements.size();
    }

    public void add(ABRResultElement aBRResultElement) {
        this.elements.add(aBRResultElement);
    }

    public ABRResultElement get(int i) {
        return this.elements.get(i);
    }
}
