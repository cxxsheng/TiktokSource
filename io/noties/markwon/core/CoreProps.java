package io.noties.markwon.core;

import io.noties.markwon.Prop;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public abstract class CoreProps {
    public static final Prop<ListItemType> LIZ = new Prop<>("list-item-type");
    public static final Prop<Integer> LIZIZ = new Prop<>("bullet-list-item-level");
    public static final Prop<Integer> LIZJ = new Prop<>("list-item-real-level");
    public static final Prop<Integer> LIZLLL = new Prop<>("ordered-list-item-number");
    public static final Prop<Boolean> LJ = new Prop<>("list-item-real-self");
    public static final Prop<Integer> LJFF = new Prop<>("heading-level");
    public static final Prop<String> LJI = new Prop<>("link-destination");
    public static final Prop<Map<String, String>> LJII = new Prop<>("link-extra");
    public static final Prop<Boolean> LJIIIIZZ = new Prop<>("paragraph-is-in-tight-list");
    public static final Prop<HashMap<String, Integer>> LJIIIZ = new Prop<>("render_node_info");
    public static final Prop<String> LJIIJ = new Prop<>("code-block-info");

    public enum ListItemType {
        BULLET,
        ORDERED
    }
}
