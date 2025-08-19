package com.bytedance.live.artist.render;

import com.bytedance.live.artist.render.RenderEntity;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;

/* loaded from: classes27.dex */
public final class RenderRequest {
    public transient float LIZIZ;
    public final TreeSet<RenderEntity> LIZ = new TreeSet<>(new Comparator() { // from class: X.0rgV
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            RenderEntity renderEntity = (RenderEntity) obj;
            RenderEntity renderEntity2 = (RenderEntity) obj2;
            int i = renderEntity.LJFF;
            int i2 = renderEntity2.LJFF;
            if (i == i2) {
                if (renderEntity.LJI - renderEntity2.LJI > 0) {
                    return 1;
                }
                return -1;
            }
            return i - i2;
        }
    });
    public final Function1<RenderEntity, Unit> LIZJ = AFLambdaS390S0000000_32.get$arr$(326);
    public final Function1<RenderEntity, Unit> LIZLLL = AFLambdaS390S0000000_32.get$arr$(325);

    public final void LIZ(Function1<? super RenderEntity, Unit> function1) {
        Iterator<RenderEntity> it = this.LIZ.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }
}
