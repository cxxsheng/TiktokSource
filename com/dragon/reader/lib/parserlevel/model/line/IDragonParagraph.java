package com.dragon.reader.lib.parserlevel.model.line;

import com.dragon.reader.lib.model.BreakType;

/* loaded from: classes43.dex */
public interface IDragonParagraph {

    public enum Type {
        PARAGRAPH,
        TITLE
    }

    BreakType getBreakAfter();

    BreakType getBreakBefore();

    MarkingElement getEndElement();

    int getEndOffset();

    int getId();

    int getIndex();

    int getLength();

    MarkingElement getStartElement();

    int getStartOffset();

    Type getType();
}
