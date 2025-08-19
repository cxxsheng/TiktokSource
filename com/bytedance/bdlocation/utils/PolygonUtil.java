package com.bytedance.bdlocation.utils;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class PolygonUtil {
    public List<PointF> vertices;

    public List<PointF> getVertices() {
        return this.vertices;
    }

    public static Builder Builder() {
        return new Builder();
    }

    public PolygonUtil() {
        this.vertices = new ArrayList();
    }

    public static class Builder {
        public List<PointF> vertices = new ArrayList();

        public PolygonUtil build() {
            if (this.vertices.size() >= 3) {
                return new PolygonUtil(this.vertices);
            }
            throw new RuntimeException("Polygon must have at least 3 points");
        }

        public Builder addVertice(PointF pointF) {
            this.vertices.add(pointF);
            return this;
        }
    }

    public Path getPolygonPath() {
        Path path = new Path();
        int i = 0;
        for (PointF pointF : this.vertices) {
            if (i == 0) {
                path.moveTo(pointF.x, pointF.y);
            } else {
                path.lineTo(pointF.x, pointF.y);
            }
            i++;
        }
        path.close();
        return path;
    }

    public void setVertices(List<PointF> list) {
        this.vertices = list;
    }

    public PolygonUtil(List<PointF> list) {
        this.vertices = list;
    }

    public boolean contains(PointF pointF) {
        return isPointInPolygon(pointF, this.vertices);
    }

    public boolean contains(List<PointF> list) {
        Iterator<PointF> it = list.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPointInPolygon(PointF pointF, List<PointF> list) {
        boolean z;
        boolean z2;
        int size = list.size() - 1;
        boolean z3 = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).y >= pointF.y) {
                z = true;
            } else {
                z = false;
            }
            if (list.get(size).y >= pointF.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2 && pointF.x <= (((list.get(size).x - list.get(i).x) * (pointF.y - list.get(i).y)) / (list.get(size).y - list.get(i).y)) + list.get(i).x) {
                z3 = !z3;
            }
            size = i;
        }
        return z3;
    }
}
